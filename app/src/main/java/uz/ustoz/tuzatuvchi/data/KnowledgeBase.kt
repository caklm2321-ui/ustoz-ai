package uz.ustoz.tuzatuvchi.data

import androidx.compose.ui.graphics.Color

object KnowledgeBase {

    val CITIES: List<String> = listOf(
        "Qo‘qon",
        "Farg‘ona",
        "Marg‘ilon",
        "Toshkent",
        "Namangan",
        "Andijon",
        "Samarqand"
    )

    val SAMPLES: List<DemoSample> = listOf(
        DemoSample(
            categoryLabel = "Maishiy texnika",
            title = "Dazmol qizimayapti",
            emoji = "♨️",
            badgeBg = Color(0xFFFEF3C7),
            gradientStart = Color(0xFFF59E0B),
            gradientEnd = Color(0xFFEA580C),
            text = "Dazmolim yoqiladi, chirog‘i ham yonadi, lekin umuman qizimayapti."
        ),
        DemoSample(
            categoryLabel = "Poyabzal",
            title = "Krossovka tagi ko‘chgan",
            emoji = "👟",
            badgeBg = Color(0xFFEDE9FE),
            gradientStart = Color(0xFF8B5CF6),
            gradientEnd = Color(0xFFEC4899),
            text = "Krossovkamning tagi (podoshvasi) old qismidan ko‘chib ketdi, yurganda ochilib qolyapti."
        ),
        DemoSample(
            categoryLabel = "Mebel/Uy-ro‘zg‘or",
            title = "Stul oyog‘i singan",
            emoji = "🪑",
            badgeBg = Color(0xFFFFEDD5),
            gradientStart = Color(0xFFB45309),
            gradientEnd = Color(0xFF78350F),
            text = "Yog‘och stulning bitta oyog‘i bo‘g‘imidan sinib qoldi, o‘tirib bo‘lmayapti."
        )
    )

    val CHIPS: List<String> = listOf(
        "📱 Telefon ekrani singan",
        "👜 Sumka zamogi buzildi",
        "🚲 Velosiped zanjiri tushyapti",
        "🫖 Choynak ishlamayapti",
        "🚰 Kran tomchilayapti",
        "🧺 Kir mashina suv chiqarmayapti"
    )

    val CATEGORIES: List<RepairCategory> = listOf(
        RepairCategory(
            id = "small",
            label = "Maishiy texnika",
            spec = "texnika",
            material = "elektron/plastik",
            decompositionYears = 300,
            gradientStart = Color(0xFFF59E0B),
            gradientEnd = Color(0xFFEA580C),
            items = listOf(
                RepairItem(listOf("dazmol", "utyug", "утюг", "дазмол"), "Dazmol", "♨️", 450_000, 45_000, 1.8, 12.4),
                RepairItem(listOf("elektr choynak", "choynak", "chaynik", "чайник", "чойнак"), "Elektr choynak", "🫖", 320_000, 35_000, 1.2, 9.6),
                RepairItem(listOf("fen", "soch quritgich", "фен"), "Soch quritgich (fen)", "💨", 350_000, 40_000, 0.7, 7.8, defaultFaultIndex = 1),
                RepairItem(listOf("changyutgich", "pilesos", "пылесос", "чангютгич"), "Changyutgich", "🧹", 1_600_000, 160_000, 5.5, 42.0, defaultFaultIndex = 2),
                RepairItem(listOf("blender", "mikser", "kofemashina", "kofe mashina", "multivarka", "toster", "myasorubka", "gosht maydalagich"), "Oshxona texnikasi", "🍳", 700_000, 70_000, 2.5, 18.0, defaultFaultIndex = 2),
                RepairItem(listOf("mikrotolqin", "mikrovolnovka", "микроволнов"), "Mikroto‘lqinli pech", "📟", 1_400_000, 150_000, 12.0, 60.0),
                RepairItem(listOf("lampa", "chiroq", "lyustra", "torsher", "лампа"), "Chiroq / lampa", "💡", 380_000, 40_000, 1.5, 11.0, defaultFaultIndex = 1),
                RepairItem(listOf("ventilyator", "вентилятор"), "Ventilyator", "🌀", 450_000, 45_000, 3.0, 20.0, defaultFaultIndex = 2)
            ),
            faults = listOf(
                RepairFault(
                    keywords = listOf("qizima", "isima", "qizdirma", "isitma", "sovuq", "qizimay"),
                    description = "Termoregulyator yoki qizdirish elementi kontakti uzilgan",
                    level = 0,
                    priceFactor = 1.0,
                    part = "Termoregulyator kontakti / termosaqlagich",
                    customSteps = listOf(
                        DiyStep("Tokdan uzing va soviting", "Buyumni rozetkadan chiqarib, kamida 30 daqiqa soviting. Hech qachon tok ostida ochmang!"),
                        DiyStep("Korpusni ochib, multimetr bilan tekshiring", "Orqa qopqoq vintlarini oching. Multimetrni «uzluksizlik» rejimiga qo‘yib, shnur va termoregulyator kontaktlarini tekshiring — signal yo‘q joy uzilgan joy."),
                        DiyStep("Kontaktni tozalang yoki almashtiring", "Kuygan kontaktni nozik jilvir qog‘oz bilan tozalang yoki 15–25 ming so‘mlik yangi termoregulyator/termosaqlagich o‘rnating. Yig‘ib, sinab ko‘ring.")
                    )
                ),
                RepairFault(listOf("yoqilma", "yonma", "ishlama", "tok", "ochib", "ishlamay"), "Elektr shnuri yoki vilka ichida sim uzilgan / termosaqlagich kuygan", 0, 0.9, "Elektr shnuri, vilka, termosaqlagich"),
                RepairFault(listOf("aylanma", "shovqin", "tortma", "sorma", "motor", "dvigatel", "gullilla"), "Dvigatel ko‘mir cho‘tkalari yeyilgan yoki podshipnik moysiz qolgan", 1, 1.5, "Ko‘mir cho‘tkalar, podshipnik"),
                RepairFault(listOf("bug", "par", "oqyap", "tomchi", "suv oq", "ohak", "nakip", "oqib"), "Bug‘/suv kanali ohak (nakip) bilan to‘lgan yoki zichlagich yeyilgan", 0, 0.8, "Bug‘ kanali, rezina zichlagich"),
                RepairFault(listOf("singan", "sindi", "sinib", "yorilgan", "darz", "tutqich", "ruchka"), "Korpus yoki tutqich mexanik shikastlangan", 0, 0.9, "Plastik korpus / tutqich")
            ),
            defaultSteps = listOf(
                DiyStep("Tokdan uzing va soviting", "Buyumni rozetkadan chiqaring va to‘liq soviting. Tok ostida hech qanday ish qilmang."),
                DiyStep("Shnur va kontaktlarni tekshiring", "Korpusni oching, multimetr bilan shnur, vilka va ichki kontaktlarni «uzluksizlik» rejimida tekshiring."),
                DiyStep("Nosoz qismni almashtiring", "Uzilgan sim yoki kuygan saqlagichni almashtiring, barcha ulanishlarni izolyatsiya qiling, yig‘ib sinab ko‘ring.")
            ),
            defaultTools = listOf("Krestli va tekis otvyortka", "Multimetr", "Nozik jilvir qog‘oz", "Izolyatsion lenta", "Ehtiyot qism (termoregulyator/saqlagich)"),
            warning = "Elektr xavfsizligi: ishni faqat rozetkadan uzilgan va sovigan buyumda bajaring."
        ),
        RepairCategory(
            id = "big",
            label = "Yirik maishiy texnika",
            spec = "yirik",
            material = "metall/elektron",
            decompositionYears = 500,
            gradientStart = Color(0xFF64748B),
            gradientEnd = Color(0xFF334155),
            items = listOf(
                RepairItem(listOf("kir yuvish", "kirmoshin", "kir mashina", "stiralka", "стиральн", "кир ювиш"), "Kir yuvish mashinasi", "🧺", 4_800_000, 450_000, 65.0, 290.0),
                RepairItem(listOf("muzlatgich", "xolodilnik", "holodilnik", "холодильник", "музлатгич"), "Muzlatgich", "🧊", 6_500_000, 600_000, 60.0, 350.0, defaultFaultIndex = 1),
                RepairItem(listOf("konditsioner", "kondisioner", "кондиционер"), "Konditsioner", "❄️", 5_500_000, 450_000, 40.0, 300.0, defaultFaultIndex = 1),
                RepairItem(listOf("televizor", "tv", "телевизор", "televizr"), "Televizor", "📺", 4_500_000, 450_000, 10.0, 250.0, defaultFaultIndex = 3),
                RepairItem(listOf("gaz plita", "plita", "duxovka", "pech", "плита"), "Gaz plita / pech", "🔥", 3_000_000, 200_000, 30.0, 120.0, defaultFaultIndex = 5),
                RepairItem(listOf("idish yuvish", "posudomoyka"), "Idish yuvish mashinasi", "🍽️", 5_000_000, 400_000, 45.0, 250.0)
            ),
            faults = listOf(
                RepairFault(
                    keywords = listOf("suv chiqar", "suv ket", "tiqil", "nasos", "filtr", "suv qol", "suv tur"),
                    description = "Drenaj nasosi filtri tiqilib qolgan",
                    level = 0,
                    priceFactor = 0.4,
                    part = "Drenaj filtri, nasos",
                    customSteps = listOf(
                        DiyStep("Tokdan uzing va suvni yoping", "Mashinani rozetkadan chiqaring, suv kranini yoping."),
                        DiyStep("Filtrni oching", "Pastki burchakdagi qopqoqni oching, tagiga lagan va latta qo‘yib, filtrni soat millariga teskari burab chiqaring."),
                        DiyStep("Tozalab joyiga qo‘ying", "Filtrdagi tanga, tugma, ip va kirlarni tozalang, iliq suvda yuving, mahkam burab qo‘ying va qisqa dastur bilan sinab ko‘ring.")
                    ),
                    customTools = listOf("Sayoz lagan yoki tog‘ora", "Latta / sochiq", "Tekis otvyortka", "Eski tish cho‘tkasi")
                ),
                RepairFault(listOf("sovutma", "muzlatma", "sovuq emas", "freon", "sovimay", "sovitmay"), "Termostat (rele) ishdan chiqqan yoki freon kamaygan", 2, 1.2, "Termostat, freon tizimi"),
                RepairFault(listOf("aylanma", "baraban", "remen", "shovqin", "titra", "sakra"), "Baraban remeni yeyilgan yoki podshipnik shovqin qilmoqda", 1, 0.8, "Remen (tasma), podshipnik"),
                RepairFault(listOf("ekran", "tasvir", "korinma", "qora", "chiziq", "rasm yoq"), "Ekran yoritgichi (LED podsvetka) lentasi kuygan", 1, 1.0, "LED podsvetka lentalari"),
                RepairFault(listOf("yoqilma", "ishlama", "tok", "yonma", "ishlamay"), "Boshqaruv platasidagi quvvat bloki yoki saqlagich kuygan", 1, 1.0, "Quvvat bloki, saqlagich"),
                RepairFault(listOf("olov", "alanga", "gorelka", "termopara", "yonmay"), "Gorelka teshiklari tiqilgan yoki termopara ishdan chiqqan", 1, 0.6, "Gorelka, termopara")
            ),
            defaultSteps = listOf(
                DiyStep("Tok, suv yoki gazni o‘chiring", "Avval qurilmani tokdan uzing; gaz/suvga ulangan bo‘lsa, ventilni yoping."),
                DiyStep("Oddiy tekshiruvlarni bajaring", "Filtrlar, shlanglar, vilka va saqlagichni ko‘zdan kechiring, changni tozalang. Ichki platalarga tegmang."),
                DiyStep("Natijani qayd eting", "Xato kodi yoki belgilarni yozib, suratga oling — muammo qolsa, bu ma’lumot ustaga vaqt va pulni tejaydi.")
            ),
            defaultTools = listOf("Otvyortka to‘plami", "Fonar", "Latta", "Telefon (xato kodini suratga olish uchun)"),
            warning = "Yirik texnika — tok, gaz va freon bilan ishlash xavfli. Faqat oddiy tozalash ishlarini o‘zingiz bajaring.",
            warningIsRed = true
        ),
        RepairCategory(
            id = "gadget",
            label = "Gadjet va elektronika",
            spec = "gadjet",
            material = "elektron",
            decompositionYears = 1000,
            gradientStart = Color(0xFF3B82F6),
            gradientEnd = Color(0xFF6366F1),
            items = listOf(
                RepairItem(listOf("telefon", "smartfon", "iphone", "ayfon", "samsung", "redmi", "xiaomi", "телефон"), "Smartfon", "📱", 3_500_000, 550_000, 0.2, 60.0),
                RepairItem(listOf("planshet", "ipad", "планшет"), "Planshet", "📲", 3_000_000, 500_000, 0.5, 90.0),
                RepairItem(listOf("noutbuk", "laptop", "kompyuter", "ноутбук", "компьютер", "macbook"), "Noutbuk", "💻", 7_000_000, 600_000, 2.2, 300.0, defaultFaultIndex = 2),
                RepairItem(listOf("quloqchin", "naushnik", "airpods", "наушник"), "Quloqchin", "🎧", 250_000, 40_000, 0.15, 4.0, defaultFaultIndex = 3),
                RepairItem(listOf("zaryadka", "zaryadlovchi", "zaryad qurilma", "kabel", "powerbank", "зарядк"), "Zaryadlovchi / kabel", "🔌", 120_000, 15_000, 0.1, 2.0, defaultFaultIndex = 1),
                RepairItem(listOf("smart soat", "aqlli soat", "smartwatch"), "Aqlli soat", "⌚", 1_200_000, 200_000, 0.05, 15.0)
            ),
            faults = listOf(
                RepairFault(
                    keywords = listOf("ekran", "displey", "oyna", "sing", "sindi", "sinib", "yorilgan", "darz", "sensor"),
                    description = "Ekran moduli (displey/sensor oynasi) singan — modulni almashtirish kerak",
                    level = 1,
                    priceFactor = 1.0,
                    part = "Ekran moduli",
                    customSteps = listOf(
                        DiyStep("Ma’lumotlarni saqlang", "Iloji bo‘lsa, telefonni bulutga yoki kompyuterga zaxiralang (backup)."),
                        DiyStep("Siniqlarni himoyalang", "Ekranga shaffof skotch yoki himoya plyonkasi yopishtiring — shisha zarralari to‘kilmaydi va barmoq kesilmaydi."),
                        DiyStep("To‘g‘ri ehtiyot qismni tanlang", "Model nomini aniqlang (Sozlamalar → Telefon haqida) va sifatli ekran modulini buyurtma qiling. O‘rnatishni ustaga ishonish tavsiya etiladi.")
                    ),
                    customTools = listOf("Himoya plyonkasi yoki skotch", "Plastik ochqich (medalyator)", "Nozik otvyortkalar to‘plami", "Fen (yelimni yumshatish uchun)")
                ),
                RepairFault(listOf("zaryad", "quvvat", "batareya", "akkumulyator", "tez tug", "tez otir", "shishgan", "shishib"), "Batareya yeyilgan yoki zaryad porti chang bilan to‘lgan", 0, 0.55, "Batareya / zaryad porti"),
                RepairFault(listOf("yoqilma", "ochib", "ishlama", "qotib", "sekin", "virus", "qizib", "qiziyap"), "Dasturiy nosozlik yoki sovutish tizimi changga to‘lgan", 1, 0.5, "Dasturiy ta’minot, sovutgich"),
                RepairFault(listOf("ovoz", "dinamik", "mikrofon", "eshitilma", "bir tomoni"), "Dinamik/mikrofon to‘rlari ifloslangan yoki sim (shleyf) uzilgan", 0, 0.4, "Dinamik, sim, razyom"),
                RepairFault(listOf("suv", "namlik", "hol bol", "suvga"), "Namlik tushgan — platani tozalash (oksidlanishni ketkazish) kerak", 2, 0.8, "Asosiy plata")
            ),
            defaultSteps = listOf(
                DiyStep("Ma’lumotlarni zaxiralang", "Har qanday ta’mirdan oldin rasmlar va kontaktlarni bulutga yoki kompyuterga saqlang."),
                DiyStep("Port va to‘rlarni tozalang", "Qurilmani o‘chirib, zaryad porti va dinamik to‘rini yog‘och tish tozalagich va yumshoq cho‘tka bilan ehtiyotkorlik bilan tozalang."),
                DiyStep("Diagnostika qiling", "Batareya holatini sozlamalardan tekshiring, boshqa kabel bilan sinab ko‘ring; muammo qolsa — ustaga yuboring.")
            ),
            defaultTools = listOf("Yog‘och tish tozalagich", "Yumshoq cho‘tka", "Mikrofibra salfetka", "Boshqa (ishlaydigan) kabel", "Izopropil spirt"),
            warning = "Shishgan batareyani teshmang va bukmang — yong‘in xavfi bor! Uni darhol ustaga topshiring."
        ),
        RepairCategory(
            id = "shoes",
            label = "Poyabzal",
            spec = "poyabzal",
            material = "rezina/sintetik",
            decompositionYears = 80,
            gradientStart = Color(0xFF8B5CF6),
            gradientEnd = Color(0xFFEC4899),
            items = listOf(
                RepairItem(listOf("krossovka", "krasovka", "krossovk", "kedi", "кроссовк", "кеды"), "Krossovka", "👟", 380_000, 40_000, 0.9, 14.0),
                RepairItem(listOf("tufli", "туфли", "tufl"), "Tufli", "👞", 450_000, 45_000, 0.8, 13.0),
                RepairItem(listOf("etik", "botinka", "ботинк", "сапог", "etiklar"), "Etik / botinka", "🥾", 650_000, 60_000, 1.4, 18.0),
                RepairItem(listOf("shippak", "tapochka", "kalish", "шлепанц"), "Shippak", "🩴", 120_000, 15_000, 0.5, 5.0),
                RepairItem(listOf("poyabzal", "oyoq kiyim", "обувь", "пойабзал"), "Poyabzal", "👟", 400_000, 40_000, 0.9, 14.0)
            ),
            faults = listOf(
                RepairFault(listOf("tagi", "tag charm", "tagcharm", "podoshva", "kochgan", "kochib", "kochdi", "ajral", "ochilib", "yelim", "ogzini och"), "Tagcharm (podoshva) yelim qatlami ajralgan", 0, 1.0, "Tagcharm yelim choki"),
                RepairFault(
                    keywords = listOf("yirtil", "sokil", "tikuv", "teshil", "teshik"),
                    description = "Ustki qism tikuvi so‘kilgan yoki mato yirtilgan",
                    level = 0,
                    priceFactor = 0.9,
                    part = "Ustki qism tikuvi",
                    customSteps = listOf(
                        DiyStep("Tozalang va quriting", "Yirtilgan joyni kir va changdan tozalang, to‘liq quriting."),
                        DiyStep("Ichidan yamoq qo‘ying", "Ichki tomondan mos rangdagi mato yamoqni maxsus yelim bilan yopishtiring."),
                        DiyStep("Mustahkam ip bilan tiking", "Neylon ip va qalin igna bilan mayda qadamlarda qo‘lda tiking, uchlarini yaxshilab tugib qo‘ying.")
                    ),
                    customTools = listOf("Qalin igna (bigiz)", "Neylon / kapron ip", "Mato yamoq", "Poyabzal yelimi", "Angishvona")
                ),
                RepairFault(listOf("poshna", "kabluk", "yeyil", "qiyshay"), "Poshna (kabluk) yeyilgan — profilaktika qo‘yish kerak", 0, 0.8, "Poshna profilaktikasi"),
                RepairFault(listOf("zamok", "fermuar", "molniya", "bogich"), "Fermuar (zamok) slayderi bo‘shashgan", 0, 0.9, "Fermuar slayderi")
            ),
            defaultSteps = listOf(
                DiyStep("Tozalang va yog‘sizlantiring", "Ko‘chgan joyni eski yelim va kirdan tozalang, mayda jilvir qog‘oz bilan g‘adir-budur qiling, aseton yoki spirt bilan arting."),
                DiyStep("Maxsus yelim surting", "Ikkala yuzaga poliuretan poyabzal yelimini yupqa qatlamda surting va 10–15 daqiqa kuting."),
                DiyStep("Qisib, 24 soat qoldiring", "Yuzalarni kuch bilan bosing, qisqich yoki rezina bog‘ich bilan mahkamlab, 24 soat tegmang. Uchini tikib qo‘ysangiz — yanada mustahkam.")
            ),
            defaultTools = listOf("Poliuretan poyabzal yelimi", "Aseton yoki spirt", "Mayda jilvir qog‘oz", "Qisqich yoki rezina bog‘ich", "Cho‘tka"),
            warning = "Yelim bilan ochiq havoda yoki shamollatiladigan xonada ishlang, qo‘lqop kiying."
        ),
        RepairCategory(
            id = "furniture",
            label = "Mebel / Uy-ro‘zg‘or",
            spec = "mebel",
            material = "yog‘och/metall",
            decompositionYears = 100,
            gradientStart = Color(0xFFB45309),
            gradientEnd = Color(0xFF78350F),
            items = listOf(
                RepairItem(listOf("stul", "стул", "taburetka", "табурет", "stulcha"), "Stul", "🪑", 350_000, 50_000, 4.5, 18.0),
                RepairItem(listOf("stol", "стол", "parta"), "Stol", "🪵", 900_000, 80_000, 15.0, 45.0, defaultFaultIndex = 1),
                RepairItem(listOf("shkaf", "javon", "tumba", "komod", "шкаф", "шифонер"), "Shkaf / javon", "🗄️", 2_500_000, 150_000, 40.0, 110.0, defaultFaultIndex = 2),
                RepairItem(listOf("divan", "диван"), "Divan", "🛋️", 4_500_000, 350_000, 45.0, 180.0, defaultFaultIndex = 1),
                RepairItem(listOf("kreslo", "кресло"), "Kreslo", "💺", 1_500_000, 150_000, 15.0, 70.0, defaultFaultIndex = 1),
                RepairItem(listOf("karavot", "krovat", "кровать", "каравот"), "Karavot", "🛏️", 3_000_000, 200_000, 35.0, 120.0, defaultFaultIndex = 1),
                RepairItem(listOf("eshik", "дверь", "darvoza"), "Eshik", "🚪", 1_500_000, 100_000, 20.0, 60.0, defaultFaultIndex = 2),
                RepairItem(listOf("mebel", "мебель"), "Mebel", "🪑", 1_200_000, 100_000, 15.0, 50.0)
            ),
            faults = listOf(
                RepairFault(listOf("oyog", "oyoq", "sing", "sinib", "sindi", "singan", "yorilgan", "darz"), "Oyoq birikmasi (shkant/ship) singan, yog‘och tolasi yorilgan", 0, 1.0, "Oyoq birikmasi (ship-uya)"),
                RepairFault(
                    keywords = listOf("qimirla", "likilla", "gijirla", "boshash", "bushash", "tebran", "qaltira"),
                    description = "Bo‘g‘imlar bo‘shashgan, eski yelim qatlami qurigan",
                    level = 0,
                    priceFactor = 0.6,
                    part = "Bo‘g‘imlar, mahkamlagichlar",
                    customSteps = listOf(
                        DiyStep("Bo‘shagan bo‘g‘imni toping", "Buyumni chayqatib, qaysi bo‘g‘im qimirlayotganini aniqlang va belgilang."),
                        DiyStep("Tozalab, yangi yelim surting", "Bo‘g‘imni ajrating, eski yelimni qirib tashlang, PVA duradgorlik yelimini surting."),
                        DiyStep("Qisib, vintlarni torting", "Qisqich bilan 24 soat qoldiring, so‘ng barcha vint va burchak mahkamlagichlarni torting.")
                    )
                ),
                RepairFault(
                    keywords = listOf("petlya", "ilgak", "yopilma", "tortma", "yashik", "napravl", "eshigi"),
                    description = "Petlya yoki yo‘naltiruvchi (napravlyayushiy) ishdan chiqqan",
                    level = 0,
                    priceFactor = 0.7,
                    part = "Petlya / yo‘naltiruvchi",
                    customSteps = listOf(
                        DiyStep("Petlyani tekshiring", "Eshikni ochib, petlya vintlari bo‘shaganini yoki petlya singanini aniqlang."),
                        DiyStep("Vint uyasini tiklang", "Vint aylanib ketsa, uyaga yelimlangan gugurt cho‘pi yoki yog‘och shkant qo‘yib, qayta burang."),
                        DiyStep("Sozlang yoki almashtiring", "Petlyaning sozlash vintlari bilan eshikni tekislang; singan bo‘lsa, 15–30 ming so‘mlik yangisini o‘rnating.")
                    ),
                    customTools = listOf("Krestli otvyortka", "Yangi petlya / vintlar", "PVA yelim", "Gugurt cho‘pi yoki shkant", "Drel")
                ),
                RepairFault(listOf("qoplama", "yirtil", "mato", "charm", "dog", "teshil"), "Qoplama (mato/charm) yirtilgan — qayta qoplash kerak", 1, 2.5, "Qoplama (peretyajka)")
            ),
            defaultSteps = listOf(
                DiyStep("Singan joyni tozalang", "Singan oyoq va uyani eski yelim, chang va qirindilardan tozalang. Yoriq bo‘lsa, ehtiyotkorlik bilan ajrating."),
                DiyStep("Yelim va shkant bilan biriktiring", "Ikkala yuzaga PVA duradgorlik yelimini surting, kerak bo‘lsa yangi yog‘och shkant (ship) qo‘yib, joyiga o‘rnating."),
                DiyStep("Qisqich bilan 24 soat qoldiring", "Qisqich yoki kamar bilan mahkam torting, ortiqcha yelimni nam latta bilan arting. 24 soatdan so‘ng burchak mahkamlagich qo‘shing.")
            ),
            defaultTools = listOf("PVA duradgorlik yelimi", "Yog‘och shkant (8 mm)", "Qisqich (struptsina) yoki kamar", "Drel", "Jilvir qog‘oz", "Rezina bolg‘a"),
            warning = "Ta’mirlangan mebelga yelim to‘liq qurimaguncha (24 soat) og‘irlik tushirmang."
        ),
        RepairCategory(
            id = "textile",
            label = "Sumka va kiyim",
            spec = "tikuv",
            material = "sintetik mato/charm",
            decompositionYears = 200,
            gradientStart = Color(0xFF0EA5E9),
            gradientEnd = Color(0xFF14B8A6),
            items = listOf(
                RepairItem(listOf("sumka", "сумк", "portfel", "hamyon"), "Sumka", "👜", 250_000, 35_000, 0.7, 9.0),
                RepairItem(listOf("ryukzak", "рюкзак", "ryuksak"), "Ryukzak", "🎒", 350_000, 40_000, 0.9, 12.0),
                RepairItem(listOf("kurtka", "palto", "куртк", "пальто", "plash"), "Kurtka", "🧥", 700_000, 50_000, 1.2, 25.0),
                RepairItem(listOf("shim", "jinsi", "dzhinsi", "koylak", "kostyum", "libos", "yubka", "джинс", "брюки"), "Kiyim", "👖", 280_000, 25_000, 0.5, 10.0, defaultFaultIndex = 2),
                RepairItem(listOf("chamadon", "чемодан"), "Chamadon", "🧳", 900_000, 80_000, 4.0, 35.0, defaultFaultIndex = 3),
                RepairItem(listOf("soyabon", "zontik", "зонт"), "Soyabon", "☂️", 120_000, 20_000, 0.4, 4.0, defaultFaultIndex = 2)
            ),
            faults = listOf(
                RepairFault(listOf("zamok", "zamogi", "fermuar", "molniya", "yopilma", "молни"), "Fermuar (zamok) slayderi bo‘shashgan yoki tishlari chiqib ketgan", 0, 1.0, "Fermuar slayderi"),
                RepairFault(
                    keywords = listOf("tutqich", "ruchka", "qayish", "bandi", "lyamka", "uzil", "uzildi"),
                    description = "Tutqich (qayish) tikuvi uzilgan",
                    level = 0,
                    priceFactor = 0.9,
                    part = "Tutqich tikuvi",
                    customSteps = listOf(
                        DiyStep("Uzilgan joyni tayyorlang", "Eski iplarni olib tashlang, tutqichni joyiga to‘g‘ri qo‘yib, to‘g‘nog‘ich bilan mahkamlang."),
                        DiyStep("Kvadrat-X tikuv bilan tiking", "Qalin neylon ip bilan «kvadrat ichida X» shaklida tiking — bu eng mustahkam usul."),
                        DiyStep("Uchlarini mahkamlang", "Ipning uchlarini bir necha marta tugib, zajigalka bilan ehtiyotkorlik bilan eriting (faqat sintetik ip).")
                    ),
                    customTools = listOf("Qalin igna", "Neylon ip", "To‘g‘nog‘ich", "Angishvona", "Qaychi")
                ),
                RepairFault(listOf("yirtil", "teshik", "teshil", "sokil", "tikuv", "sokildi"), "Mato yirtilgan yoki tikuv so‘kilgan", 0, 0.8, "Mato / tikuv"),
                RepairFault(listOf("gildirak", "koles", "gildiragi"), "Chamadon g‘ildiragi singan", 0, 1.1, "G‘ildirak bloki"),
                RepairFault(listOf("tugma", "knopka", "pugovitsa"), "Tugma/knopka uzilgan", 0, 0.4, "Tugma")
            ),
            defaultSteps = listOf(
                DiyStep("Slayderni tekshiring", "Fermuarni oxirigacha tushiring, tishlar butunligini va slayder bo‘shaganini tekshiring."),
                DiyStep("Slayderni yengil qising", "Ombir bilan slayderning ikki yon tomonini juda yengil qising — u tishlarni qayta tuta boshlaydi."),
                DiyStep("Moylab sinab ko‘ring", "Tishlarga sham yoki quruq sovun surting, bir necha marta ochib-yoping. Tishlar singan bo‘lsa — slayderni almashtiring.")
            ),
            defaultTools = listOf("Ombir (passatij)", "Sham yoki quruq sovun", "Igna va mustahkam ip", "Ehtiyot slayder")
        ),
        RepairCategory(
            id = "bike",
            label = "Velosiped va transport",
            spec = "velo",
            material = "metall/rezina",
            decompositionYears = 500,
            gradientStart = Color(0xFF22C55E),
            gradientEnd = Color(0xFF0D9488),
            items = listOf(
                RepairItem(listOf("velosiped", "velik", "велосипед", "велик"), "Velosiped", "🚲", 2_200_000, 120_000, 14.0, 96.0),
                RepairItem(listOf("samokat", "самокат"), "Samokat", "🛴", 1_800_000, 150_000, 9.0, 70.0),
                RepairItem(listOf("aravacha", "kolyaska", "коляска"), "Bolalar aravachasi", "👶", 1_500_000, 100_000, 8.0, 50.0, defaultFaultIndex = 3)
            ),
            faults = listOf(
                RepairFault(listOf("gildirak", "shina", "kamera", "teshil", "dami", "havo", "pachaq", "yorilgan"), "Ichki kamera teshilgan — yamoq (latka) kerak", 0, 0.4, "Ichki kamera"),
                RepairFault(
                    keywords = listOf("zanjir", "tsep", "sakra", "tushib", "tushyap"),
                    description = "Zanjir cho‘zilgan yoki yulduzchadan tushib ketmoqda",
                    level = 0,
                    priceFactor = 0.6,
                    part = "Zanjir, tezlik almashtirgich",
                    customSteps = listOf(
                        DiyStep("Zanjirni joyiga kiygizing", "Velosipedni teskari qo‘ying, zanjirni kichik yulduzchaga ilib, pedalni sekin aylantiring."),
                        DiyStep("Tozalang va moylang", "Zanjirni latta bilan artib, har bir bo‘g‘imga 1 tomchidan maxsus moy tomizing."),
                        DiyStep("Tarangligini sozlang", "Orqa g‘ildirak gaykalarini bo‘shatib, g‘ildirakni orqaga torting — zanjir 1–1.5 sm salqi bo‘lsin.")
                    ),
                    customTools = listOf("Zanjir moyi", "Latta", "Kalitlar to‘plami (15 mm)", "Qo‘lqop")
                ),
                RepairFault(listOf("tormoz", "toxta", "toxtamay"), "Tormoz kolodkalari yeyilgan, trosi bo‘shashgan", 0, 0.7, "Kolodka, tros"),
                RepairFault(listOf("spitsa", "qiyshay", "vosmyorka", "egil", "egilgan"), "G‘ildirak qiyshaygan (vosmyorka) — spitsalarni tortish kerak", 1, 1.0, "G‘ildirak spitsalari")
            ),
            defaultSteps = listOf(
                DiyStep("G‘ildirakni yechib, kamerani chiqaring", "Shina ochqich bilan shinani chetidan ko‘tarib, ichki kamerani ehtiyotkorlik bilan chiqaring."),
                DiyStep("Teshikni toping", "Kamerani shishirib, suvli idishga botiring — pufakchalar chiqqan joy teshik. Belgilab qo‘ying."),
                DiyStep("Yamoq yopishtiring", "Joyni jilvirlang, yelim surting, 5 daqiqadan so‘ng yamoqni mahkam bosing. Shinani joyiga qo‘yib, me’yorida shishiring.")
            ),
            defaultTools = listOf("Yamoq to‘plami (aptechka)", "Shina ochqich (montirovka)", "Nasos", "Kalitlar to‘plami", "Suvli idish"),
            warning = "Ta’mirdan so‘ng tormozni albatta sinab ko‘ring."
        ),
        RepairCategory(
            id = "plumb",
            label = "Santexnika",
            spec = "santex",
            material = "metall/plastik",
            decompositionYears = 400,
            gradientStart = Color(0xFF06B6D4),
            gradientEnd = Color(0xFF2563EB),
            items = listOf(
                RepairItem(listOf("kran", "smesitel", "jomrak", "смеситель", "кран"), "Kran (smesitel)", "🚰", 350_000, 40_000, 1.2, 10.0),
                RepairItem(listOf("unitaz", "bachok", "бачок", "унитаз"), "Unitaz bachogi", "🚽", 600_000, 50_000, 3.0, 25.0),
                RepairItem(listOf("dush", "лейка", "душ"), "Dush", "🚿", 300_000, 30_000, 0.8, 7.0, defaultFaultIndex = 1)
            ),
            faults = listOf(
                RepairFault(listOf("oqyap", "tomchi", "tomizyap", "oqib", "sizib", "tomayap", "toxtamay", "oqadi"), "Rezina prokladka (zichlagich) yoki kran-buksa yeyilgan", 0, 1.0, "Prokladka / kran-buksa"),
                RepairFault(listOf("bosim", "sekin", "kam suv", "tiqil", "ohak"), "Aerator (to‘rcha) ohak bilan tiqilgan", 0, 0.5, "Aerator to‘rchasi"),
                RepairFault(listOf("tutqich", "ruchka", "dastak", "sing", "singan", "sindi"), "Tutqich yoki kartrij singan", 0, 1.3, "Kartrij / tutqich")
            ),
            defaultSteps = listOf(
                DiyStep("Suvni yoping", "Kvartira yoki xonadagi asosiy ventilni yoping, kranni ochib qolgan suvni chiqaring."),
                DiyStep("Kranni ajrating", "Dekorativ qopqoqni olib, rozvodnoy kalit bilan kran-buksani burab chiqaring."),
                DiyStep("Prokladkani almashtiring", "3–5 ming so‘mlik yangi rezina prokladkani qo‘ying, rezbaga FUM lenta o‘rab, yig‘ing va suvni oching.")
            ),
            defaultTools = listOf("Rozvodnoy kalit", "Yangi prokladka / kran-buksa", "FUM lenta", "Latta", "Sirka (ohakni tozalash uchun)")
        ),
        RepairCategory(
            id = "acc",
            label = "Soat va aksessuarlar",
            spec = "soat",
            material = "metall/shisha",
            decompositionYears = 1000,
            gradientStart = Color(0xFFA16207),
            gradientEnd = Color(0xFFCA8A04),
            items = listOf(
                RepairItem(listOf("soat", "часы", "qol soati"), "Qo‘l soati", "⌚", 400_000, 40_000, 0.1, 5.0),
                RepairItem(listOf("kozoynak", "ochki", "очки", "кўзойнак"), "Ko‘zoynak", "👓", 350_000, 40_000, 0.05, 2.0, defaultFaultIndex = 2)
            ),
            faults = listOf(
                RepairFault(listOf("toxta", "yurma", "batareyka", "orqada", "qoldi"), "Batareyka tugagan yoki mexanizm moyi qotgan", 0, 0.5, "Batareyka / mexanizm"),
                RepairFault(listOf("oyna", "sing", "singan", "darz", "tirnal", "linza"), "Oyna/linza singan yoki tirnalgan", 0, 1.0, "Oyna / linza"),
                RepairFault(listOf("qayish", "bilaguzuk", "dastak", "vint", "ramka", "bosh", "tushib"), "Qayish yoki ramka vinti chiqib ketgan", 0, 0.4, "Qayish / mikrovint")
            ),
            defaultSteps = listOf(
                DiyStep("Yaxshi yoritilgan joy tanlang", "Mayda detallar yo‘qolmasligi uchun stolga oq mato yozing."),
                DiyStep("Mikrovintni joyiga qo‘ying", "Nozik otvyortka bilan vintni burang; tushib qolsa, iplik qulfi yelimidan bir tomchi tomizing."),
                DiyStep("Batareykani almashtiring", "Orqa qopqoqni ochqich bilan oching, bir xil markali batareyka qo‘yib, qopqoqni yoping.")
            ),
            defaultTools = listOf("Nozik otvyortkalar to‘plami", "Pinset", "Orqa qopqoq ochqich", "Mikrofibra salfetka", "Mos batareyka")
        )
    )

    val GENERIC: RepairCategory = RepairCategory(
        id = "generic",
        label = "Umumiy buyum",
        spec = "universal",
        material = "aralash (plastik/metall)",
        decompositionYears = 250,
        gradientStart = Color(0xFF10B981),
        gradientEnd = Color(0xFF0F766E),
        items = emptyList(),
        faults = listOf(
            RepairFault(listOf("sing", "sinib", "sindi", "singan", "yorilgan", "darz", "kochgan", "kochib", "ajral"), "Mexanik shikast: korpus yoki biriktiruvchi qism singan", 0, 1.0, "Biriktiruvchi qism"),
            RepairFault(listOf("ishlama", "yoqilma", "yonma", "tok", "ishlamay", "ochib"), "Elektr zanjirida uzilish yoki kontakt oksidlangan", 1, 1.2, "Elektr kontaktlari"),
            RepairFault(listOf("yirtil", "teshik", "teshil", "sokil"), "Material yirtilgan yoki tikuv so‘kilgan", 0, 0.8, "Material / tikuv"),
            RepairFault(listOf("oqyap", "tomchi", "sizib", "oqib"), "Zichlagich (prokladka) yeyilgan", 0, 0.6, "Zichlagich"),
            RepairFault(emptyList(), "Umumiy eskirish: biriktiruvchi qismlar bo‘shashgan yoki yeyilgan", 0, 1.0, "Mahkamlagichlar")
        ),
        defaultSteps = listOf(
            DiyStep("Ko‘zdan kechiring va suratga oling", "Shikast joyini yaxshi yorug‘likda ko‘rib chiqing, suratga oling — bu usta bilan muloqotni tezlashtiradi."),
            DiyStep("Xavfsiz holatga keltiring", "Elektr bo‘lsa tokdan uzing; changni tozalang, bo‘shagan vint va mahkamlagichlarni torting."),
            DiyStep("Oddiy biriktirish yoki ustaga", "Mayda siniqni universal yelim bilan biriktiring; murakkab bo‘lsa, «Ustaga yuborish» bo‘limidan foydalaning.")
        ),
        defaultTools = listOf("Otvyortka to‘plami", "Universal yelim", "Ombir (passatij)", "Izolyatsion lenta", "Jilvir qog‘oz")
    )

    val MASTERS: Map<String, MasterSpec> = mapOf(
        "texnika" to MasterSpec("Maishiy texnika ustasi", listOf("Akmaljon Rahimov", "Sherzod Qodirov", "Ravshan Ergashev"), listOf("6 oy", "3 oy", "6 oy")),
        "yirik" to MasterSpec("Yirik texnika ustasi", listOf("Bahodir Yusupov", "Jasurbek Mirzayev", "Olimjon Tursunov"), listOf("1 yil", "6 oy", "6 oy")),
        "gadjet" to MasterSpec("Gadjet ustasi", listOf("Diyorbek Sobirov", "Javohir Alimov", "Sardor Nazarov"), listOf("3 oy", "6 oy", "3 oy")),
        "poyabzal" to MasterSpec("Poyabzal ustasi", listOf("Abdurashid aka", "Muhammadali Xoliqov", "Ilhom Rasulov"), listOf("3 oy", "2 oy", "3 oy")),
        "mebel" to MasterSpec("Duradgor-mebel ustasi", listOf("Valijon Usmonov", "Farrux Hamidov", "Komil Saidov"), listOf("1 yil", "6 oy", "6 oy")),
        "tikuv" to MasterSpec("Tikuvchi-ta’mirchi", listOf("Dilnoza Karimova", "Gulnora Abdullayeva", "Mohira Zokirova"), listOf("3 oy", "2 oy", "3 oy")),
        "velo" to MasterSpec("Veloservis ustasi", listOf("Shohruh Islomov", "Azizbek Qosimov", "Bekzod Jo‘rayev"), listOf("3 oy", "3 oy", "2 oy")),
        "santex" to MasterSpec("Santexnik", listOf("Nodir Ahmedov", "Umid Toshpo‘latov", "Rustam Holmatov"), listOf("6 oy", "6 oy", "3 oy")),
        "soat" to MasterSpec("Soatsoz-ustasi", listOf("Habibullo aka", "Anvar Sharipov", "Otabek Nurmatov"), listOf("6 oy", "3 oy", "3 oy")),
        "universal" to MasterSpec("Universal usta", listOf("Akmaljon Rahimov", "Valijon Usmonov", "Dilnoza Karimova"), listOf("3 oy", "6 oy", "3 oy"))
    )

    val M_BASE: List<MasterBase> = listOf(
        MasterBase(4.9, 312, 800, "12 yil", "~25 daqiqa", "Istiqlol ko‘chasi, 14-uy", 1.0, Color(0xFF10B981)),
        MasterBase(4.8, 187, 1300, "8 yil", "~40 daqiqa", "Markaziy bozor yonida", 0.95, Color(0xFF3B82F6)),
        MasterBase(4.7, 96, 2100, "15 yil", "~1 soat", "Navbahor mahallasi", 1.1, Color(0xFF8B5CF6))
    )
}
