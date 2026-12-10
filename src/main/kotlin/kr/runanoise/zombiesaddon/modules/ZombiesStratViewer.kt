package kr.runanoise.zombiesaddon.modules

import kr.runanoise.zombiesaddon.KeyBindings
import kr.runanoise.zombiesaddon.hudeditor.HudManager
import kr.runanoise.zombiesaddon.utils.fr
import kr.runanoise.zombiesaddon.utils.getX
import kr.runanoise.zombiesaddon.utils.getY
import kr.runanoise.zombiesaddon.utils.isDisable
import net.minecraft.client.gui.Gui
import net.minecraftforge.client.event.RenderGameOverlayEvent
import net.minecraftforge.fml.common.gameevent.InputEvent.KeyInputEvent
import org.apache.commons.lang3.text.WordUtils
import kotlin.math.max


object ZombiesStratViewer: Module("Zombies Strat Viewer") {
    private const val PAD = 2

    var enabled = false
    val stratLines = mutableListOf<String>()
    var currentLine = 0
    var linesOfView = 1
    private val actualLines = mutableListOf<String>()
    private var width = 0
    private var height = 0

    fun refreshActualLines() {
        width = 0
        height = 0
        actualLines.clear()
        for (i in currentLine..<currentLine + linesOfView) {
            if (i >= stratLines.size) continue
            var line = stratLines[i]
            if (line.isEmpty()) {
                actualLines += $$"$CONTROL EMPTY$"
                height += 10
            } else {
                line = WordUtils.wrap(line, 55)
                val strArr = line.split("\n").map { it.replace("\r", "") }
                for (str in strArr) {
                    actualLines += str
                    width = max(width, fr.getStringWidth(str))
                    height += 10
                }
                if (i + 1 < currentLine + linesOfView) {
                    actualLines += $$"$HEY CONTROL$"
                    height += 5
                }
            }
        }
    }

    override fun onKeyInput(event: KeyInputEvent) {
        if (KeyBindings.zsvScrollDown.isPressed) {
            if (isDisable() || !isEnable()) return
            if (currentLine + 1 < stratLines.size) currentLine++
            refreshActualLines()
        }
        if (KeyBindings.zsvScrollUp.isPressed) {
            if (isDisable() || !isEnable()) return
            if (currentLine > 0) currentLine--
            refreshActualLines()
        }
    }

    override fun onRender(event: RenderGameOverlayEvent.Text) {
        if (actualLines.isEmpty()) return

        val boxWidth = width + PAD * 2
        val boxHeight = height + PAD * 2
        val (left, top) = boxPosition(boxWidth, boxHeight)

        Gui.drawRect(left, top, left + boxWidth, top + boxHeight, 0x55555555)

        val textX = (left + PAD).toFloat()
        var y = top + PAD

        for (str in actualLines)
            when (str) {
                $$"$HEY CONTROL$" -> y += 5
                $$"$CONTROL EMPTY$" -> y += 10
                else -> {
                    fr.drawStringWithShadow(str, textX, y.toFloat(), 0xffffff)
                    y += 10
                }
            }
    }

    private fun boxPosition(boxWidth: Int, boxHeight: Int): Pair<Int, Int> {
        val element = HudManager.getZsvElement()

        val left = (if (element.anchor.right) element.absoluteX + element.width - boxWidth else element.absoluteX)
            .coerceIn(0, max(getX() - boxWidth, 0))
        val top = (if (element.anchor.bottom) element.absoluteY + element.height - boxHeight else element.absoluteY)
            .coerceIn(0, max(getY() - boxHeight, 0))

        return left to top
    }

    override fun isEnable() = enabled
}