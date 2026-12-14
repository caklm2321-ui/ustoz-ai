package uz.ustoz.tuzatuvchi.data

import androidx.compose.ui.graphics.Color

data class DiyStep(
    val title: String,
    val description: String
)

data class RepairFault(
    val keywords: List<String>,
    val description: String,
    val level: Int, // 0 = easy, 1 = medium, 2 = complex
    val priceFactor: Double = 1.0,
    val part: String,
    val customSteps: List<DiyStep>? = null,
    val customTools: List<String>? = null
)

data class RepairItem(
    val keywords: List<String>,
    val name: String,
    val emoji: String,
    val newPrice: Long,
    val repairPrice: Long,
    val wasteKg: Double,
    val co2Kg: Double,
    val defaultFaultIndex: Int = 0
)

data class RepairCategory(
    val id: String,
    val label: String,
    val spec: String,
    val material: String,
    val decompositionYears: Int,
    val gradientStart: Color,
    val gradientEnd: Color,
    val items: List<RepairItem>,
    val faults: List<RepairFault>,
    val defaultSteps: List<DiyStep>,
    val defaultTools: List<String>,
    val warning: String = "",
    val warningIsRed: Boolean = false
)

data class MasterSpec(
    val role: String,
    val names: List<String>,
    val warranties: List<String>
)

data class MasterBase(
    val rating: Double,
    val reviews: Int,
    val distanceMeters: Int,
    val experience: String,
    val eta: String,
    val address: String,
    val priceMultiplier: Double,
    val avatarColor: Color
)

data class MasterCardData(
    val index: Int,
    val name: String,
    val initials: String,
    val role: String,
    val rating: Double,
    val reviews: Int,
    val distanceFormatted: String,
    val warranty: String,
    val address: String,
    val experience: String,
    val priceUzs: Long,
    val eta: String,
    val avatarColor: Color
)

data class DemoSample(
    val categoryLabel: String,
    val title: String,
    val emoji: String,
    val badgeBg: Color,
    val gradientStart: Color,
    val gradientEnd: Color,
    val text: String
)

enum class DiagnosisMode {
    ITEM, CATEGORY, GENERIC
}

data class DiagnosisResult(
    val category: RepairCategory,
    val item: RepairItem,
    val fault: RepairFault,
    val newPrice: Long,
    val repairPrice: Long,
    val savings: Long,
    val savingsPct: Int,
    val wasteKg: Double,
    val co2Kg: Double,
    val ecoPoints: Int,
    val confidence: Int,
    val mode: DiagnosisMode,
    val description: String,
    val previousEcoTotal: Int
)

data class GlobalStats(
    val itemsFixed: Int = 1248,
    val wasteKg: Double = 3400.0,
    val moneySavedUzs: Long = 420_000_000L,
    val myEcoPoints: Int = 0
)

data class OrderConfirmation(
    val orderId: String,
    val masterName: String,
    val masterRole: String,
    val itemName: String,
    val estimatedPrice: Long,
    val savedMoney: Long
)

enum class Step3Tab {
    MASTERS, DIY
}
