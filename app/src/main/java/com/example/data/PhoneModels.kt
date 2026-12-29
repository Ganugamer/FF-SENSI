package com.example.data

enum class PhoneBrand(val displayName: String, val shortLabel: String) {
    SAMSUNG("Samsung", "Samsung"),
    REDMI("Redmi / Xiaomi", "Redmi"),
    REALME("Realme", "Realme"),
    VIVO("Vivo", "Vivo"),
    OPPO("Oppo", "Oppo"),
    POCO("Poco", "Poco"),
    IQOO("iQOO", "iQOO"),
    ONEPLUS("OnePlus", "OnePlus"),
    IPHONE("iPhone", "iPhone"),
    CUSTOM("Other / Custom", "Custom"),
}

enum class RamOption(
    val label: String,
    val tierTag: String,
    val generalOffset: Int,
    val redDotOffset: Int,
    val scope2xOffset: Int,
    val scope4xOffset: Int,
    val sniperOffset: Int,
    val freeLookOffset: Int,
    val baseFireButtonPct: Int,
    val baseDpi: Int,
    val graphicsTip: String,
) {
    RAM_2GB(
        label = "2GB",
        tierTag = "Ultra-Lite",
        generalOffset = 28,
        redDotOffset = 24,
        scope2xOffset = 20,
        scope4xOffset = 18,
        sniperOffset = 10,
        freeLookOffset = 16,
        baseFireButtonPct = 41,
        baseDpi = 460,
        graphicsTip = "Use Smooth graphics + Normal FPS to reduce drag lag and keep aim responsive.",
    ),
    RAM_3GB(
        label = "3GB",
        tierTag = "Entry",
        generalOffset = 22,
        redDotOffset = 19,
        scope2xOffset = 16,
        scope4xOffset = 14,
        sniperOffset = 8,
        freeLookOffset = 12,
        baseFireButtonPct = 43,
        baseDpi = 500,
        graphicsTip = "Run Smooth graphics + High FPS. High sensitivity compensates for lighter touch sampling.",
    ),
    RAM_4GB(
        label = "4GB",
        tierTag = "Balanced",
        generalOffset = 14,
        redDotOffset = 12,
        scope2xOffset = 10,
        scope4xOffset = 8,
        sniperOffset = 5,
        freeLookOffset = 8,
        baseFireButtonPct = 45,
        baseDpi = 540,
        graphicsTip = "Standard graphics + High FPS gives consistent drag recoil control in clash squad.",
    ),
    RAM_6GB(
        label = "6GB",
        tierTag = "Smooth",
        generalOffset = 6,
        redDotOffset = 6,
        scope2xOffset = 5,
        scope4xOffset = 4,
        sniperOffset = 2,
        freeLookOffset = 4,
        baseFireButtonPct = 48,
        baseDpi = 580,
        graphicsTip = "Standard or Ultra with High FPS works great; clear background apps before ranked.",
    ),
    RAM_8GB(
        label = "8GB",
        tierTag = "Pro",
        generalOffset = -2,
        redDotOffset = -2,
        scope2xOffset = -2,
        scope4xOffset = -1,
        sniperOffset = -2,
        freeLookOffset = -2,
        baseFireButtonPct = 51,
        baseDpi = 620,
        graphicsTip = "Ultra graphics + High FPS. Keep drag pull short and controlled for crisp headlocks.",
    ),
    RAM_12GB_PLUS(
        label = "12GB+",
        tierTag = "Flagship",
        generalOffset = -10,
        redDotOffset = -9,
        scope2xOffset = -8,
        scope4xOffset = -6,
        sniperOffset = -6,
        freeLookOffset = -6,
        baseFireButtonPct = 54,
        baseDpi = 680,
        graphicsTip = "Max/Ultra graphics + High FPS. Low touch latency rewards steady, accurate swipe speed.",
    ),
}

enum class Playstyle(val label: String) {
    BALANCED("Balanced"),
    ONE_TAP("One-Tap"),
    RUSH_SMG("Rush SMG"),
}

data class PhoneDevice(
    val id: String,
    val brand: PhoneBrand,
    val model: String,
    val displaySpec: String,
    val touchBias: Int = 0,
    val dpiBias: Int = 0,
    val fireButtonBias: Int = 0,
    val isIos: Boolean = false,
    val isCustom: Boolean = false,
) {
    val fullName: String
        get() = if (isCustom) model else model
}

object PhoneCatalog {
    val customDevice = PhoneDevice(
        id = "custom_phone",
        brand = PhoneBrand.CUSTOM,
        model = "Other / Custom Phone",
        displaySpec = "Universal Android Profile",
        touchBias = 2,
        dpiBias = 0,
        fireButtonBias = 0,
        isCustom = true,
    )

    val devices: List<PhoneDevice> = listOf(
        // Samsung
        PhoneDevice("sam_s24u", PhoneBrand.SAMSUNG, "Samsung Galaxy S24 Ultra", "120Hz AMOLED • Flagship", touchBias = -6, dpiBias = 40, fireButtonBias = 2),
        PhoneDevice("sam_s23fe", PhoneBrand.SAMSUNG, "Samsung Galaxy S23 FE", "120Hz AMOLED • Pro", touchBias = -2, dpiBias = 20, fireButtonBias = 1),
        PhoneDevice("sam_a55", PhoneBrand.SAMSUNG, "Samsung Galaxy A55 5G", "120Hz Super AMOLED", touchBias = 2, dpiBias = 10),
        PhoneDevice("sam_a35", PhoneBrand.SAMSUNG, "Samsung Galaxy A35 5G", "120Hz Super AMOLED", touchBias = 4, dpiBias = 0),
        PhoneDevice("sam_m34", PhoneBrand.SAMSUNG, "Samsung Galaxy M34 5G", "120Hz AMOLED", touchBias = 6, dpiBias = -10),
        PhoneDevice("sam_a15", PhoneBrand.SAMSUNG, "Samsung Galaxy A15 5G", "90Hz AMOLED • Entry", touchBias = 8, dpiBias = -20, fireButtonBias = -2),
        PhoneDevice("sam_a14", PhoneBrand.SAMSUNG, "Samsung Galaxy A14", "90Hz LCD • Budget", touchBias = 10, dpiBias = -20, fireButtonBias = -2),

        // Redmi / Xiaomi
        PhoneDevice("red_n13pp", PhoneBrand.REDMI, "Redmi Note 13 Pro+", "120Hz Curved AMOLED", touchBias = -2, dpiBias = 20, fireButtonBias = 1),
        PhoneDevice("red_n13_5g", PhoneBrand.REDMI, "Redmi Note 13 5G", "120Hz AMOLED", touchBias = 3, dpiBias = 10),
        PhoneDevice("red_n12p", PhoneBrand.REDMI, "Redmi Note 12 Pro 5G", "120Hz AMOLED", touchBias = 2, dpiBias = 20),
        PhoneDevice("red_n11", PhoneBrand.REDMI, "Redmi Note 11", "90Hz AMOLED", touchBias = 7, dpiBias = -10, fireButtonBias = -1),
        PhoneDevice("red_13c", PhoneBrand.REDMI, "Redmi 13C", "90Hz LCD • Budget", touchBias = 10, dpiBias = -20, fireButtonBias = -2),
        PhoneDevice("red_12_5g", PhoneBrand.REDMI, "Redmi 12 5G", "90Hz LCD", touchBias = 8, dpiBias = -10, fireButtonBias = -1),
        PhoneDevice("xia_14", PhoneBrand.REDMI, "Xiaomi 14", "120Hz LTPO OLED", touchBias = -6, dpiBias = 40, fireButtonBias = 2),

        // Realme
        PhoneDevice("rlm_gt6t", PhoneBrand.REALME, "Realme GT 6T", "120Hz LTPO • Gaming", touchBias = -5, dpiBias = 40, fireButtonBias = 1),
        PhoneDevice("rlm_gtn3", PhoneBrand.REALME, "Realme GT Neo 3", "120Hz AMOLED • Fast Touch", touchBias = -3, dpiBias = 30),
        PhoneDevice("rlm_n70p", PhoneBrand.REALME, "Realme Narzo 70 Pro", "120Hz AMOLED", touchBias = 2, dpiBias = 10),
        PhoneDevice("rlm_12pp", PhoneBrand.REALME, "Realme 12 Pro+ 5G", "120Hz Curved OLED", touchBias = 1, dpiBias = 20),
        PhoneDevice("rlm_11x", PhoneBrand.REALME, "Realme 11x 5G", "120Hz Display", touchBias = 5, dpiBias = 0),
        PhoneDevice("rlm_c67", PhoneBrand.REALME, "Realme C67 5G", "120Hz LCD • Entry", touchBias = 8, dpiBias = -15, fireButtonBias = -2),

        // Vivo
        PhoneDevice("viv_v30p", PhoneBrand.VIVO, "Vivo V30 Pro", "120Hz AMOLED", touchBias = -2, dpiBias = 20),
        PhoneDevice("viv_t3", PhoneBrand.VIVO, "Vivo T3 5G", "120Hz AMOLED • Fast", touchBias = 1, dpiBias = 15),
        PhoneDevice("viv_v29", PhoneBrand.VIVO, "Vivo V29 5G", "120Hz Curved AMOLED", touchBias = 0, dpiBias = 20),
        PhoneDevice("viv_t2x", PhoneBrand.VIVO, "Vivo T2x 5G", "60Hz LCD • Value", touchBias = 9, dpiBias = -10, fireButtonBias = -1),
        PhoneDevice("viv_y200e", PhoneBrand.VIVO, "Vivo Y200e 5G", "120Hz AMOLED", touchBias = 5, dpiBias = 0),
        PhoneDevice("viv_y28", PhoneBrand.VIVO, "Vivo Y28 5G", "90Hz LCD • Entry", touchBias = 9, dpiBias = -20, fireButtonBias = -2),

        // Oppo
        PhoneDevice("opp_r12p", PhoneBrand.OPPO, "Oppo Reno 12 Pro", "120Hz AMOLED", touchBias = -2, dpiBias = 20),
        PhoneDevice("opp_r11", PhoneBrand.OPPO, "Oppo Reno 11 5G", "120Hz Curved OLED", touchBias = 1, dpiBias = 10),
        PhoneDevice("opp_f27p", PhoneBrand.OPPO, "Oppo F27 Pro+ 5G", "120Hz AMOLED", touchBias = 2, dpiBias = 10),
        PhoneDevice("opp_k12x", PhoneBrand.OPPO, "Oppo K12x 5G", "120Hz LCD", touchBias = 6, dpiBias = 0),
        PhoneDevice("opp_a79", PhoneBrand.OPPO, "Oppo A79 5G", "90Hz FHD+", touchBias = 7, dpiBias = -10, fireButtonBias = -1),
        PhoneDevice("opp_a38", PhoneBrand.OPPO, "Oppo A38", "90Hz LCD • Budget", touchBias = 10, dpiBias = -20, fireButtonBias = -2),

        // Poco
        PhoneDevice("poc_f6", PhoneBrand.POCO, "Poco F6 5G", "120Hz AMOLED • Gaming", touchBias = -6, dpiBias = 40, fireButtonBias = 2),
        PhoneDevice("poc_x6p", PhoneBrand.POCO, "Poco X6 Pro", "120Hz 1.5K • Gaming", touchBias = -4, dpiBias = 35, fireButtonBias = 1),
        PhoneDevice("poc_x6", PhoneBrand.POCO, "Poco X6 5G", "120Hz AMOLED", touchBias = 0, dpiBias = 20),
        PhoneDevice("poc_f5", PhoneBrand.POCO, "Poco F5 5G", "120Hz AMOLED • Fast Touch", touchBias = -3, dpiBias = 30),
        PhoneDevice("poc_x5p", PhoneBrand.POCO, "Poco X5 Pro", "120Hz AMOLED", touchBias = 2, dpiBias = 15),
        PhoneDevice("poc_m6p", PhoneBrand.POCO, "Poco M6 Pro", "90Hz/120Hz • Value", touchBias = 6, dpiBias = 0),

        // iQOO
        PhoneDevice("iq_12", PhoneBrand.IQOO, "iQOO 12 5G", "144Hz Esports AMOLED", touchBias = -8, dpiBias = 50, fireButtonBias = 2),
        PhoneDevice("iq_neo9p", PhoneBrand.IQOO, "iQOO Neo 9 Pro", "144Hz Gaming Display", touchBias = -6, dpiBias = 40, fireButtonBias = 2),
        PhoneDevice("iq_z9", PhoneBrand.IQOO, "iQOO Z9 5G", "120Hz AMOLED • Fast Touch", touchBias = -1, dpiBias = 25),
        PhoneDevice("iq_z9x", PhoneBrand.IQOO, "iQOO Z9x 5G", "120Hz LCD", touchBias = 3, dpiBias = 10),
        PhoneDevice("iq_z7p", PhoneBrand.IQOO, "iQOO Z7 Pro", "120Hz Curved AMOLED", touchBias = -1, dpiBias = 20),
        PhoneDevice("iq_neo7", PhoneBrand.IQOO, "iQOO Neo 7", "120Hz AMOLED • Gaming", touchBias = -3, dpiBias = 30),

        // OnePlus
        PhoneDevice("op_12", PhoneBrand.ONEPLUS, "OnePlus 12", "120Hz LTPO • Flagship", touchBias = -7, dpiBias = 45, fireButtonBias = 2),
        PhoneDevice("op_12r", PhoneBrand.ONEPLUS, "OnePlus 12R", "120Hz ProXDR • Gaming", touchBias = -5, dpiBias = 35, fireButtonBias = 1),
        PhoneDevice("op_n4", PhoneBrand.ONEPLUS, "OnePlus Nord 4", "120Hz AMOLED", touchBias = -2, dpiBias = 20),
        PhoneDevice("op_ce4", PhoneBrand.ONEPLUS, "OnePlus Nord CE 4", "120Hz AMOLED", touchBias = 1, dpiBias = 15),
        PhoneDevice("op_ce3l", PhoneBrand.ONEPLUS, "OnePlus Nord CE 3 Lite", "120Hz LCD", touchBias = 5, dpiBias = 0),
        PhoneDevice("op_11r", PhoneBrand.ONEPLUS, "OnePlus 11R", "120Hz Fluid AMOLED", touchBias = -4, dpiBias = 30),

        // iPhone
        PhoneDevice("ip_16pm", PhoneBrand.IPHONE, "iPhone 16 Pro Max", "120Hz ProMotion • iOS", touchBias = -10, fireButtonBias = 4, isIos = true),
        PhoneDevice("ip_15p", PhoneBrand.IPHONE, "iPhone 15 Pro", "120Hz ProMotion • iOS", touchBias = -9, fireButtonBias = 3, isIos = true),
        PhoneDevice("ip_15", PhoneBrand.IPHONE, "iPhone 15", "60Hz Super Retina • iOS", touchBias = -5, fireButtonBias = 2, isIos = true),
        PhoneDevice("ip_14p", PhoneBrand.IPHONE, "iPhone 14 Pro", "120Hz ProMotion • iOS", touchBias = -8, fireButtonBias = 3, isIos = true),
        PhoneDevice("ip_13", PhoneBrand.IPHONE, "iPhone 13", "60Hz OLED • iOS", touchBias = -4, fireButtonBias = 2, isIos = true),
        PhoneDevice("ip_12", PhoneBrand.IPHONE, "iPhone 12", "60Hz OLED • iOS", touchBias = -2, fireButtonBias = 1, isIos = true),
        PhoneDevice("ip_11", PhoneBrand.IPHONE, "iPhone 11", "60Hz Liquid Retina • iOS", touchBias = 1, fireButtonBias = 0, isIos = true),
        PhoneDevice("ip_se3", PhoneBrand.IPHONE, "iPhone SE (3rd Gen)", "Compact Retina • iOS", touchBias = 3, fireButtonBias = -2, isIos = true),

        customDevice,
    )
}
