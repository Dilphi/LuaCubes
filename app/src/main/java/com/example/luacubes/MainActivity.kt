package com.example.luacubes

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    private var idx = 0
    private lateinit var title: TextView
    private lateinit var task: TextView
    private lateinit var status: TextView
    private lateinit var codeEdit: EditText
    private lateinit var nextBtn: Button
    private lateinit var targetView: IsoView
    private lateinit var myView: IsoView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = findViewById(R.id.title)
        task = findViewById(R.id.task)
        status = findViewById(R.id.status)
        codeEdit = findViewById(R.id.codeEdit)
        nextBtn = findViewById(R.id.nextBtn)
        targetView = findViewById(R.id.targetView)
        myView = findViewById(R.id.myView)
        targetView.color = Color.parseColor("#4FC3F7")
        myView.color = Color.parseColor("#81C784")

        findViewById<Button>(R.id.runBtn).setOnClickListener { run() }
        nextBtn.setOnClickListener { idx++; loadLevel() }
        loadLevel()
    }

    private fun loadLevel() {
        val level = levels[idx]
        title.text = level.title
        task.text = level.task
        codeEdit.setText(level.starter)
        targetView.cells = level.cells
        myView.cells = emptySet()
        status.text = ""
        nextBtn.visibility = View.GONE
    }

    private fun run() {
        val level = levels[idx]
        try {
            val mine = runLua(codeEdit.text.toString())
            myView.cells = mine
            if (mine == level.cells) {
                status.text = "Верно! ✅"
                if (idx < levels.lastIndex) nextBtn.visibility = View.VISIBLE
                else status.text = "Верно! Все уровни пройдены 🎉"
            } else {
                status.text = "Не совпадает: у тебя ${mine.size}, нужно ${level.cells.size} блоков"
            }
        } catch (e: Throwable) {
            status.text = "Ошибка: ${e.message}"
        }
    }
}