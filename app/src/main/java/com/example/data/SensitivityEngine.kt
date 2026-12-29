package com.example.data

data class SensitivityResult(
    val deviceDisplayName: String,
    val ramLabel: String,
    val playstyle: Playstyle,
    val general: Int,
    val redDot: Int,
    val scope2x: Int,
    val scope4x: Int,
    val sniperScope: Int,
    val freeLook: Int,
    val fireButtonSizePct: Int,
    val dpiValueLabel: String,
    val dpiSubnote: String,
    val proTip: String,
    val isIos: Boolean,
) {
    fun toClipboardText(): String = buildString {
        appendLine("FF Sensi Setup — $deviceDisplayName ($ramLabel RAM)")
        appendLine("Playstyle: ${playstyle.label} | Scale: 200")
        appendLine("--------------------------------")
        appendLine("General: $general")
        appendLine("Red Dot: $redDot")
        appendLine("2x Scope: $scope2x")
        appendLine("4x Scope: $scope4x")
        appendLine("Sniper Scope: $sniperScope")
        appendLine("Free Look: $freeLook")
        appendLine("Fire Button Size: $fireButtonSizePct%")
        appendLine("Recommended DPI: $dpiValueLabel")
        append("Tip: $proTip")
    }
}

object SensitivityEngine {
    private const val MAX_SCALE = 200
    private const val MIN_SCALE = 40

    fun calculate(
        device: PhoneDevice,
        customPhoneName: String,
        ram: RamOption,
        playstyle: Playstyle,
    ): SensitivityResult {
        val displayName = if (device.isCustom && customPhoneName.isNotBlank()) {
            customPhoneName.trim()
        } else {
            device.fullName
        }

        val baseGeneral = 166
        val baseRedDot = 156
        val base2x = 144
        val base4x = 124
        val baseSniper = 80
        val baseFreeLook = 136

        val psGeneral = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 8
            Playstyle.RUSH_SMG -> 6
        }
        val psRedDot = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 9
            Playstyle.RUSH_SMG -> 5
        }
        val ps2x = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 3
            Playstyle.RUSH_SMG -> 8
        }
        val ps4x = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 2
            Playstyle.RUSH_SMG -> 5
        }
        val psSniper = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> -4
            Playstyle.RUSH_SMG -> 4
        }
        val psFreeLook = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 2
            Playstyle.RUSH_SMG -> 12
        }
        val psFireButton = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> -3
            Playstyle.RUSH_SMG -> 2
        }
        val psDpi = when (playstyle) {
            Playstyle.BALANCED -> 0
            Playstyle.ONE_TAP -> 40
            Playstyle.RUSH_SMG -> 20
        }

        val touchBias = device.touchBias
        val general = (baseGeneral + ram.generalOffset + touchBias + psGeneral).coerceIn(MIN_SCALE, MAX_SCALE)
        val redDot = (baseRedDot + ram.redDotOffset + touchBias + psRedDot).coerceIn(MIN_SCALE, MAX_SCALE)
        val scope2x = (base2x + ram.scope2xOffset + (touchBias * 0.85f).toInt() + ps2x).coerceIn(MIN_SCALE, MAX_SCALE)
        val scope4x = (base4x + ram.scope4xOffset + (touchBias * 0.75f).toInt() + ps4x).coerceIn(MIN_SCALE, MAX_SCALE)
        val sniper = (baseSniper + ram.sniperOffset + (touchBias * 0.5f).toInt() + psSniper).coerceIn(MIN_SCALE, 140)
        val freeLook = (baseFreeLook + ram.freeLookOffset + (touchBias * 0.8f).toInt() + psFreeLook).coerceIn(MIN_SCALE, MAX_SCALE)

        val fireButtonPct = (ram.baseFireButtonPct + device.fireButtonBias + psFireButton).coerceIn(38, 62)

        val dpiLabel: String
        val dpiSubnote: String
        if (device.isIos) {
            dpiLabel = "Default"
            dpiSubnote = "iOS has no DPI setting. Try Pointer Speed at 70–80% in Accessibility."
        } else {
            val rawDpi = ram.baseDpi + device.dpiBias + psDpi
            val roundedDpi = ((rawDpi + 10) / 20) * 20
            val safeDpi = roundedDpi.coerceIn(420, 800)
            dpiLabel = "$safeDpi DPI"
            dpiSubnote = "Developer Options → Smallest width. Avoid exceeding 800."
        }

        val proTip = buildString {
            append(ram.graphicsTip)
            if (device.isIos) {
                append(" Keep swipe motion crisp for iOS high-frequency touch response.")
            } else if (playstyle == Playstyle.ONE_TAP) {
                append(" Place the fire button slightly lower for longer upward J-drag arcs.")
            } else if (playstyle == Playstyle.RUSH_SMG) {
                append(" Pair higher 2x and Free Look with fast rotation for close-range tracking.")
            }
        }

        return SensitivityResult(
            deviceDisplayName = displayName,
            ramLabel = ram.label,
            playstyle = playstyle,
            general = general,
            redDot = redDot,
            scope2x = scope2x,
            scope4x = scope4x,
            sniperScope = sniper,
            freeLook = freeLook,
            fireButtonSizePct = fireButtonPct,
            dpiValueLabel = dpiLabel,
            dpiSubnote = dpiSubnote,
            proTip = proTip,
            isIos = device.isIos,
        )
    }
}
