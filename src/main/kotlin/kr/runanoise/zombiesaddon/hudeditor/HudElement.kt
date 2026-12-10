package kr.runanoise.zombiesaddon.hudeditor

import kr.runanoise.zombiesaddon.enums.HudAnchor
import kr.runanoise.zombiesaddon.utils.fr
import kr.runanoise.zombiesaddon.utils.getX
import kr.runanoise.zombiesaddon.utils.getY
import net.minecraft.client.gui.Gui

class HudElement(
    val contexts: List<String>,
    anchor: HudAnchor,
    var x: Double,
    var y: Double,
    val width: Int,
    val height: Int,
    val defaultAnchor: HudAnchor,
    val defaultX: () -> Int,
    val defaultY: () -> Int,
) {
    var anchor = anchor
        get() = if (x < 0 && y < 0) defaultAnchor else field
        set(value) {
            if (x < 0 && y < 0) {
                field = value
                return
            }
            val l = absoluteX
            val t = absoluteY
            field = value
            place(l, t)
        }

    private val maxLeft get() = maxOf(getX() - width, 0)
    private val maxTop get() = maxOf(getY() - height, 0)

    val absoluteX
        get() = if (x < 0) defaultX()
        else ((if (anchor.right) 1.0 - x else x) * maxLeft).toInt().coerceIn(0, maxLeft)
    val absoluteY
        get() = if (y < 0) defaultY()
        else ((if (anchor.bottom) 1.0 - y else y) * maxTop).toInt().coerceIn(0, maxTop)

    fun isMouseHover(mouseX: Int, mouseY: Int) =
        mouseX in absoluteX..<absoluteX + width && mouseY in absoluteY..<absoluteY + height

    fun moveTo(left: Int, top: Int, snap: Int = 0) {
        var l = left.coerceIn(0, maxLeft)
        var t = top.coerceIn(0, maxTop)

        if (l <= snap) l = 0 else if (maxLeft - l <= snap) l = maxLeft
        if (t <= snap) t = 0 else if (maxTop - t <= snap) t = maxTop

        if (l == 0) anchor = anchor.withRight(false) else if (l == maxLeft) anchor = anchor.withRight(true)
        if (t == 0) anchor = anchor.withBottom(false) else if (t == maxTop) anchor = anchor.withBottom(true)

        place(l, t)
    }

    private fun place(left: Int, top: Int) {
        x = if (maxLeft == 0) 0.0 else (if (anchor.right) maxLeft - left else left).toDouble() / maxLeft
        y = if (maxTop == 0) 0.0 else (if (anchor.bottom) maxTop - top else top).toDouble() / maxTop
    }

    fun reset() {
        x = -1.0
        y = -1.0
        anchor = defaultAnchor
    }

    fun textX(text: String) = (if (anchor.right) absoluteX + width - fr.getStringWidth(text) else absoluteX).toFloat()
    fun textY(lineCount: Int) =
        (if (anchor.bottom) absoluteY + height - fr.FONT_HEIGHT * lineCount else absoluteY).toFloat()

    fun render(isSelected: Boolean, isHovered: Boolean) {
        contexts.forEachIndexed { i, text ->
            fr.drawStringWithShadow(
                text,
                textX(text),
                textY(contexts.size) + fr.FONT_HEIGHT * i,
                0xffffff
            )
        }

        val fill = when {
            isSelected -> 0x50ffffff
            isHovered -> 0x40ffffff
            else -> 0x20ffffff
        }
        Gui.drawRect(absoluteX, absoluteY, absoluteX + width, absoluteY + height, fill)

        if (isSelected) {
            outline()
            val mx = if (anchor.right) absoluteX + width - 3 else absoluteX
            val my = if (anchor.bottom) absoluteY + height - 3 else absoluteY
            Gui.drawRect(mx, my, mx + 3, my + 3, 0xffff5555.toInt())
        }
    }

    private fun outline() {
        val l = absoluteX
        val t = absoluteY
        val r = l + width
        val b = t + height
        val color = 0xffffff55.toInt()
        Gui.drawRect(l, t, r, t + 1, color)
        Gui.drawRect(l, b - 1, r, b, color)
        Gui.drawRect(l, t, l + 1, b, color)
        Gui.drawRect(r - 1, t, r, b, color)
    }
}