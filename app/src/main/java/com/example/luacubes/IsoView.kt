package com.example.luacubes

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View

class IsoView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    var cells: Set<Cell> = emptySet()
        set(v) { field = v; invalidate() }
    var color: Int = Color.parseColor("#4FC3F7")

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; strokeWidth = 1.5f; this.color = Color.argb(90, 0, 0, 0)
    }
    private val path = Path()

    override fun onMeasure(w: Int, h: Int) {
        val size = MeasureSpec.getSize(w)
        setMeasuredDimension(size, size) // квадратный вид
    }

    override fun onDraw(canvas: Canvas) {
        val u = width / (2f * N)
        val ox = width / 2f
        val oy = 4.7f * u
        fun px(x: Int, z: Int) = ox + (x - z) * u
        fun py(x: Int, y: Int, z: Int) = oy + (x + z) * u / 2f - y * u * 0.9f

        fun face(c: Int, vararg p: Triple<Int, Int, Int>) {
            path.reset()
            p.forEachIndexed { i, (x, y, z) ->
                if (i == 0) path.moveTo(px(x, z), py(x, y, z)) else path.lineTo(px(x, z), py(x, y, z))
            }
            path.close()
            fill.color = c
            canvas.drawPath(path, fill)
            canvas.drawPath(path, stroke)
        }

        for ((x, y, z) in cells.sortedBy { it.first + it.second + it.third }) {
            face(color, Cell(x, y + 1, z), Cell(x + 1, y + 1, z), Cell(x + 1, y + 1, z + 1), Cell(x, y + 1, z + 1))
            face(shade(color, 0.75f), Cell(x, y, z + 1), Cell(x + 1, y, z + 1), Cell(x + 1, y + 1, z + 1), Cell(x, y + 1, z + 1))
            face(shade(color, 0.55f), Cell(x + 1, y, z), Cell(x + 1, y, z + 1), Cell(x + 1, y + 1, z + 1), Cell(x + 1, y + 1, z))
        }
    }

    private fun shade(c: Int, k: Float) =
        Color.rgb((Color.red(c) * k).toInt(), (Color.green(c) * k).toInt(), (Color.blue(c) * k).toInt())
}