package kr.runanoise.zombiesaddon.enums

enum class ZombiesMap {
    DEAD_END, BAD_BLOOD, ALIEN_ARCADIUM, PRISON;

    fun getNormalGameMode() = when (this) {
        DEAD_END -> GameMode.DEAD_END_NORMAL
        BAD_BLOOD -> GameMode.BAD_BLOOD_NORMAL
        ALIEN_ARCADIUM -> GameMode.ALIEN_ARCADIUM
        PRISON -> GameMode.PRISON_NORMAL
    }

    override fun toString(): String {
        return when (this) {
            DEAD_END -> "Dead End"
            BAD_BLOOD -> "Bad Blood"
            ALIEN_ARCADIUM -> "Alien Arcadium"
            PRISON -> "Prison"
        }
    }
}

enum class Difficulty {
    NORMAL, HARD, RIP
}

enum class Status {
    SURVIVE, REVIVE, DEAD, QUIT
}

enum class HudAnchor(val right: Boolean, val bottom: Boolean, val label: String) {
    TOP_LEFT(false, false, "Top Left"),
    TOP_RIGHT(true, false, "Top Right"),
    BOTTOM_LEFT(false, true, "Bottom Left"),
    BOTTOM_RIGHT(true, true, "Bottom Right");

    fun next() = HudAnchor.entries[(ordinal + 1) % HudAnchor.entries.size]

    fun withRight(right: Boolean) = of(right, bottom)
    fun withBottom(bottom: Boolean) = of(right, bottom)

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.name == text } ?: TOP_LEFT
        fun of(right: Boolean, bottom: Boolean) = entries.firstOrNull { it.right == right && it.bottom == bottom } ?: TOP_LEFT
    }
}

enum class Language(val text: String) {
    AUTO("Auto"),
    KO_KR("한국어 (한국)"),
    EN_US("English (US)"),
    JA_JP("日本語 (日本)");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: AUTO
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}

enum class SemiPvMode(val text: String) {
    LINEAR("Linear"), FIXED("Fixed"), SMOOTH("Smooth"), SHARP("Sharp");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: LINEAR
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}

enum class ITTextStyle(val text: String) {
    ZOMBIES_ADDON("0:10.0"), DETAILS("0:10.00"), SST("00:10");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: ZOMBIES_ADDON
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}


enum class ITMode(val text: String) {
    SERVER("Server"), CLIENT("Client");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: SERVER
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}
enum class WDTextStyle(val text: String) {

    ZOMBIES_ADDON("W1: 0:10.0"), DETAILS("W1: 0:10.00"), SST("W1 10:00");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: ZOMBIES_ADDON
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}

enum class WDHighlightStyle(val text: String) {

    ZOMBIES_ADDON("Zombies Addon"), ZOMBIES_UTILS("Zombies Utils");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: ZOMBIES_ADDON
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}

enum class WDOffsetMode {
    OFF, RL_MODE, WRATH_MODE
}

enum class SegFileMode(val text: String) {
    DAY7("7 Days"), DAY14("14 Days"), DAY30("30 Days"), MONTH6("6 Months"), YEAR1("1 Year"), NEVER("Never");

    override fun toString() = text

    companion object {
        fun fromText(text: String) = entries.firstOrNull { it.text == text } ?: DAY7
        val arrays get() = entries.map { it.text }.toTypedArray()
    }
}