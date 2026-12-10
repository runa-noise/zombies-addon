package kr.runanoise.zombiesaddon.hudeditor

import kr.runanoise.zombiesaddon.NAME
import kr.runanoise.zombiesaddon.VERSION
import kr.runanoise.zombiesaddon.config.ZAConfig
import kr.runanoise.zombiesaddon.enums.HudAnchor
import kr.runanoise.zombiesaddon.utils.fr
import kr.runanoise.zombiesaddon.utils.getX
import kr.runanoise.zombiesaddon.utils.getYFont

object HudManager {
    private val hudElements = mutableListOf<HudElement>()
    var editing: List<HudElement> = emptyList()
        private set

    private fun create(): List<HudElement> {
        val h = ZAConfig.hud
        var list: List<String>
        return listOf(
            HudElement(
                listOf("§e$NAME v$VERSION"),
                h.modName.anchor, h.modName.x, h.modName.y,
                fr.getStringWidth("$NAME v$VERSION"), fr.FONT_HEIGHT,
                HudAnchor.TOP_RIGHT, getX("$NAME v$VERSION"), 1
            ),
            HudElement(
                listOf("§ePlayer Visibility: §coff", "§eBlock Alarm: §aon", "§eAuto Rejoin: §coff").also { list = it },
                h.toggleText.anchor, h.toggleText.x, h.toggleText.y,
                list.maxOf { fr.getStringWidth(it) }, fr.FONT_HEIGHT * 3,
                HudAnchor.TOP_RIGHT, getX(list.run {
                    val max = maxOf { fr.getStringWidth(it) }
                    first { fr.getStringWidth(it) == max }
                }), fr.FONT_HEIGHT + 1
            ),
            HudElement(
                listOf("0:00.0"),
                h.internalTimer.anchor, h.internalTimer.x, h.internalTimer.y,
                fr.getStringWidth("0:00.0"), fr.FONT_HEIGHT,
                HudAnchor.BOTTOM_RIGHT, getX("0:00.0"), getYFont()
            ),
            HudElement(
                listOf("§5➤§a W1: 0:10.0", "§eW2: 0:20.0", "§8W3: 0:30.0", "§8W4: 0:40.0", "§8W5: 0:50.0", "§8W6: 1:00.0", "§8W7: 1:10.0", "§8W8: 1:20.0"),
                h.waveDelays.anchor, h.waveDelays.x, h.waveDelays.y,
                fr.getStringWidth("➤ W1: 0:10.0"), fr.FONT_HEIGHT * 8,
                HudAnchor.BOTTOM_RIGHT, getX("➤ W1: 0:10.0"), getYFont() - fr.FONT_HEIGHT * 8
            ),
            HudElement(
                listOf("Zombies Strat Viewer", "Sample Text1", "Sample Text2"),
                h.zsv.anchor, h.zsv.x, h.zsv.y,
                fr.getStringWidth("Zombies Strat Viewer"), fr.FONT_HEIGHT * 3,
                HudAnchor.TOP_LEFT, 1, 1
            ),
            HudElement(
                listOf("§6Alley§d 4§e:§2 al1 al2 al3 al4", "§6Office§d 2§e:§2 o1 o2§c o3", "§6Hotel§d 6§e:§2 h1 h2 h3 h4 h5 h6", "§6Apartments§d 4§e:§2 a1 a2 a3 a4", "§6Power Station§d 2§e:§2 ps1 ps2§c ps3", "§6Rooftop§d 1§e:§c rt1§2 rt2§c rt3 rt4", "§6Garden§d 2§e:§2 g1§c g2§2 g3", "§6Gallery§d 2§e:§c gal1§2 gal2 gal3").also { list = it },
                h.sla.anchor, h.sla.x, h.sla.y,
                list.maxOf { fr.getStringWidth(it) }, fr.FONT_HEIGHT * 8,
                HudAnchor.TOP_LEFT, 1, 1
            ),
            HudElement(
                listOf("§cInsta Kill:§f Round 24", "§9Max Ammo:§f Round 102", "§5Shopping Spree:§f Round 97", "§6Double Gold:§f 60s", "§9Carpenter:§f 60s", "§6Bonus Gold:§f 60s").also { list = it },
                h.pow.anchor, h.pow.x, h.pow.y,
                list.maxOf { fr.getStringWidth(it) }, fr.FONT_HEIGHT * 6,
                HudAnchor.BOTTOM_RIGHT, getX(list.run {
                    val max = maxOf { fr.getStringWidth(it) }
                    first { fr.getStringWidth(it) == max }
                }), getYFont() - fr.FONT_HEIGHT * 14
            )
        )
    }

    fun reload() {
        hudElements.clear()
        hudElements += create()
    }

    fun startEditing() {
        editing = create()
    }

    fun reset() {
        editing.forEach { it.reset() }
    }

    fun save() {
        val h = ZAConfig.hud
        h.modName.set(editing[0])
        h.toggleText.set(editing[1])
        h.internalTimer.set(editing[2])
        h.waveDelays.set(editing[3])
        h.zsv.set(editing[4])
        h.sla.set(editing[5])
        h.pow.set(editing[6])
        h.save()
        reload()
    }

    fun getModNameX() = hudElements[0].textX("$NAME v$VERSION")
    fun getModNameY() = hudElements[0].textY(1)

    fun getToggleTextX(text: String) = hudElements[1].textX(text)
    fun getToggleTextY(lines: Int = 3) = hudElements[1].textY(lines)

    fun getInternalTimerX(text: String) = hudElements[2].textX(text)
    fun getInternalTimerY(lines: Int = 1) = hudElements[2].textY(lines)

    fun getWaveDelaysX(text: String) = hudElements[3].textX(text)
    fun getWaveDelaysY(lines: Int = 8) = hudElements[3].textY(lines)

    fun getZsvX(text: String) = hudElements[4].textX(text)
    fun getZsvY(lines: Int) = hudElements[4].textY(lines)

    fun getSlaX(text: String) = hudElements[5].textX(text)
    fun getSlaY(lines: Int) = hudElements[5].textY(lines)

    fun getPowX(text: String) = hudElements[6].textX(text)
    fun getPowY(lines: Int = 6) = hudElements[6].textY(lines)
}