package uz.ustoz.tuzatuvchi.domain

import uz.ustoz.tuzatuvchi.data.DiagnosisMode
import uz.ustoz.tuzatuvchi.data.DiagnosisResult
import uz.ustoz.tuzatuvchi.data.KnowledgeBase
import uz.ustoz.tuzatuvchi.data.MasterCardData
import uz.ustoz.tuzatuvchi.data.RepairCategory
import uz.ustoz.tuzatuvchi.data.RepairFault
import uz.ustoz.tuzatuvchi.data.RepairItem
import java.util.Locale
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.roundToLong

object DiagnosisEngine {

    private const val WORD_BOUNDARY = "(^|[^a-z0-9\\u0400-\\u04ff])"

    fun groupNumber(n: Number): String {
        val rounded = n.toDouble().roundToLong()
        val s = abs(rounded).toString()
        val sb = StringBuilder()
        var count = 0
        for (i in s.length - 1 downTo 0) {
            sb.append(s[i])
            count++
            if (count % 3 == 0 && i > 0) sb.append(' ')
        }
        val formatted = sb.reverse().toString()
        return if (rounded < 0) "-$formatted" else formatted
    }

    fun groupComma(n: Number): String {
        val rounded = n.toDouble().roundToLong()
        return String.format(Locale.US, "%,d", rounded)
    }

    fun formatSom(n: Number): String = "${groupNumber(n)} so‘m"

    fun roundTo5k(n: Double): Long {
        val rounded = (n / 5000.0).roundToLong() * 5000L
        return max(5000L, rounded)
    }

    fun trimDecimal(value: Double, decimals: Int): String {
        val factor = Math.pow(10.0, decimals.toDouble())
        val rounded = (value * factor).roundToLong() / factor
        return if (rounded % 1.0 == 0.0) {
            rounded.toLong().toString()
        } else {
            String.format(Locale.US, "%.${decimals}f", rounded)
                .trimEnd('0')
                .trimEnd('.')
        }
    }

    fun formatDistance(meters: Int): String {
        return if (meters < 1000) "$meters m" else "${trimDecimal(meters / 1000.0, 1)} km"
    }

    fun normalize(s: String?): String {
        return (" " + (s ?: "") + " ")
            .lowercase(Locale.ROOT)
            .replace(Regex("[‘’'`ʻʼ´]"), "")
            .replace(Regex("[_\\-.,;:!?()«»\"/\\\\]+"), " ")
            .replace(Regex("\\s+"), " ")
    }

    private fun hasKeyword(normalizedText: String, keyword: String): Boolean {
        val regex = Regex(WORD_BOUNDARY + Regex.escape(keyword))
        return regex.containsMatchIn(normalizedText)
    }

    fun fnv1aHash(s: String): Int {
        var h = 2166136261u
        for (ch in s) {
            h = h xor ch.code.toUInt()
            h *= 16777619u
        }
        val signed = h.toInt()
        return if (signed == Int.MIN_VALUE) 0 else abs(signed)
    }

    fun diagnose(
        description: String,
        selectedCategoryId: String,
        fileName: String,
        imageSeedLength: Int,
        currentEcoTotal: Int
    ): DiagnosisResult {
        val descTrimmed = description.trim()
        val fileBase = fileName.replace(Regex("\\.[a-z0-9]+$", RegexOption.IGNORE_CASE), "")
        val normalized = normalize("$descTrimmed $fileBase")

        var bestCategory: RepairCategory? = null
        var bestItem: RepairItem? = null
        var bestScore = Double.NEGATIVE_INFINITY

        for (category in KnowledgeBase.CATEGORIES) {
            for (item in category.items) {
                for (kw in item.keywords) {
                    if (hasKeyword(normalized, kw)) {
                        val match = Regex(WORD_BOUNDARY + Regex.escape(kw)).find(normalized)
                        val pos = match?.range?.first ?: 0
                        val score = kw.length * 10.0 - pos * 0.01
                        if (score > bestScore) {
                            bestScore = score
                            bestCategory = category
                            bestItem = item
                        }
                    }
                }
            }
        }

        var mode = DiagnosisMode.ITEM
        if (bestCategory == null && selectedCategoryId != "auto") {
            val chosen = KnowledgeBase.CATEGORIES.firstOrNull { it.id == selectedCategoryId }
            if (chosen != null) {
                bestCategory = chosen
                bestItem = chosen.items.first()
                mode = DiagnosisMode.CATEGORY
            }
        }

        val h = fnv1aHash(normalized + imageSeedLength.toString())
        val finalCat: RepairCategory
        val finalItem: RepairItem

        if (bestCategory != null && bestItem != null) {
            finalCat = bestCategory
            finalItem = bestItem
        } else {
            mode = DiagnosisMode.GENERIC
            finalCat = KnowledgeBase.GENERIC
            val np = 250_000L + (h % 12) * 50_000L
            val w = 0.8 + (h % 22) / 10.0
            val words = descTrimmed.split(Regex("\\s+")).filter { it.isNotBlank() }.take(3).joinToString(" ")
            val itemName = if (words.isNotBlank()) {
                "«${words.replace(Regex("[.,!?]+$"), "")}»"
            } else {
                "Yuklangan buyum"
            }
            val rp = (np * (0.1 + (h % 5) * 0.02)).roundToLong()
            finalItem = RepairItem(
                keywords = emptyList(),
                name = itemName,
                emoji = "🧰",
                newPrice = np,
                repairPrice = rp,
                wasteKg = w,
                co2Kg = w * 6.5
            )
        }

        var matchedFault: RepairFault? = null
        for (fl in finalCat.faults) {
            if (fl.keywords.any { hasKeyword(normalized, it) }) {
                matchedFault = fl
                break
            }
        }

        val faultMatched = matchedFault != null
        val finalFault = matchedFault ?: run {
            val idx = finalItem.defaultFaultIndex
            if (idx in finalCat.faults.indices) {
                finalCat.faults[idx]
            } else if (finalCat.id == "generic") {
                finalCat.faults.last()
            } else {
                finalCat.faults.first()
            }
        }

        val newP = roundTo5k(finalItem.newPrice.toDouble())
        var repP = roundTo5k(finalItem.repairPrice * finalFault.priceFactor)
        if (repP >= newP * 0.6) {
            repP = roundTo5k(newP * 0.45)
        }
        val save = newP - repP
        val pct = ((save.toDouble() / newP.toDouble()) * 100.0).roundToInt()
        val w = (finalItem.wasteKg * 100.0).roundToInt() / 100.0
        val c = (finalItem.co2Kg * 10.0).roundToInt() / 10.0
        val pts = min(1500, max(50, (((w * 50.0 + c * 5.0) / 10.0).roundToInt()) * 10))
        val conf = when (mode) {
            DiagnosisMode.ITEM -> if (faultMatched) 93 + (h % 5) else 87 + (h % 4)
            DiagnosisMode.CATEGORY -> 80 + (h % 5)
            DiagnosisMode.GENERIC -> 71 + (h % 6)
        }

        return DiagnosisResult(
            category = finalCat,
            item = finalItem,
            fault = finalFault,
            newPrice = newP,
            repairPrice = repP,
            savings = save,
            savingsPct = pct,
            wasteKg = w,
            co2Kg = c,
            ecoPoints = pts,
            confidence = conf,
            mode = mode,
            description = descTrimmed,
            previousEcoTotal = currentEcoTotal
        )
    }

    fun buildMasters(result: DiagnosisResult, city: String): List<MasterCardData> {
        val spec = KnowledgeBase.MASTERS[result.category.spec]
            ?: KnowledgeBase.MASTERS.getValue("universal")
        val mult = if (city == "Qo‘qon") 1.0 else 1.0 + (fnv1aHash(city) % 4) / 10.0

        return KnowledgeBase.M_BASE.mapIndexed { index, base ->
            val name = spec.names[index]
            val initials = name.split(" ")
                .filter { it.isNotBlank() }
                .map { it.first().uppercaseChar() }
                .take(2)
                .joinToString("")
            val distMeters = (((base.distanceMeters * mult) / 100.0).roundToInt()) * 100
            val price = roundTo5k(result.repairPrice * base.priceMultiplier)
            MasterCardData(
                index = index,
                name = name,
                initials = initials,
                role = spec.role,
                rating = base.rating,
                reviews = base.reviews,
                distanceFormatted = formatDistance(distMeters),
                warranty = spec.warranties[index],
                address = "$city, ${base.address}",
                experience = base.experience,
                priceUzs = price,
                eta = base.eta,
                avatarColor = base.avatarColor
            )
        }
    }

    fun computeLevel(totalEco: Int): Pair<String, Int> {
        return when {
            totalEco < 500 -> "Yashil Yangi" to 500
            totalEco < 1500 -> "Eko Faol" to 1500
            totalEco < 4000 -> "Tabiat Himoyachisi" to 4000
            else -> "Eko Ustoz" to 10_000
        }
    }

    fun computeTreeEquivalence(co2Kg: Double): String {
        val months = co2Kg / 2.07
        return if (months <= 24.0) {
            "1 ta yosh daraxtning ${max(1, months.roundToInt())} oylik ishiga teng"
        } else {
            "${max(2, (co2Kg / 24.8).roundToInt())} ta yosh daraxtning 1 yillik ishiga teng"
        }
    }
}
