package com.pr.firstproject

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class ColorGameActivity : AppCompatActivity() {
    private lateinit var buttons: Array<Button>
    private var level = 1
    private lateinit var tvLevel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_color_game)
        tvLevel = findViewById(R.id.tvLevel)

        buttons = arrayOf(
            findViewById(R.id.btn1), findViewById(R.id.btn2), findViewById(R.id.btn3),
            findViewById(R.id.btn4), findViewById(R.id.btn5), findViewById(R.id.btn6),
            findViewById(R.id.btn7), findViewById(R.id.btn8), findViewById(R.id.btn9),
            findViewById(R.id.btn10), findViewById(R.id.btn11), findViewById(R.id.btn12),
            findViewById(R.id.btn13), findViewById(R.id.btn14), findViewById(R.id.btn15)
        )

        startGame()
    }

    private fun startGame() {
        tvLevel.text = "Рівень $level"
        for (button in buttons) {
            val color = randomColor()
            button.setBackgroundColor(color)
            button.tag = color // зберігаємо поточний колір
            button.setOnClickListener {
                changeColor(button)
                checkWin()
            }
        }
    }

    private fun randomColor(): Int {
        return when (Random.nextInt(3)) {
            0 -> getColor(R.color.red)
            1 -> getColor(R.color.yellow)
            else -> getColor(R.color.green)
        }
    }

    private fun changeColor(button: Button) {
        val currentColor = button.tag as? Int ?: getColor(R.color.red)
        var newColor: Int
        do {
            newColor = randomColor()
        } while (newColor == currentColor) // поки новий колір той самий, генеруємо ще
        button.setBackgroundColor(newColor)
        button.tag = newColor // оновлюємо колір
    }

    private fun checkLevel1(): Boolean {
        val firstColor = buttons[0].tag as Int

        for (button in buttons) {
            if (button.tag as Int != firstColor)
                return false
        }
        return true
    }

    private fun checkLevel2(): Boolean {

        val col1Color = buttons[0].tag as Int
        val col2Color = buttons[1].tag as Int
        val col3Color = buttons[2].tag as Int

        // 1 стовпчик
        for (i in 0 until buttons.size step 3) {
            if (buttons[i].tag != col1Color) return false
        }

        // 2 стовпчик
        for (i in 1 until buttons.size step 3) {
            if (buttons[i].tag != col2Color) return false
        }

        // 3 стовпчик
        for (i in 2 until buttons.size step 3) {
            if (buttons[i].tag != col3Color) return false
        }

        // кольори стовпців мають бути різні
        if (col1Color == col2Color || col1Color == col3Color || col2Color == col3Color) {
            return false
        }

        return true
    }

    private fun checkLevel3(): Boolean {
        val red = getColor(R.color.red)
        var index = 0

        // прохід по рядках
        for (row in 0 until 5) {
            var redCount = 0

            // прохід по стовпчиках
            for (col in 0 until 3) {
                val color = buttons[index].tag as Int
                if (color == red) {
                    redCount++
                }
                index++
            }

            // перевірка чи кнопка червоного кольору одна
            if (redCount != 1) {
                return false
            }
        }
        return true
    }

    private fun checkLevel4(): Boolean {

        // перевірка рядків
        for (i in 0 until buttons.size step 3) {
            val color1 = buttons[i].tag as Int
            val color2 = buttons[i+1].tag as Int
            val color3 = buttons[i+2].tag as Int

            if (color1 == color2) return false
            if (color2 == color3) return false
        }

        // перевірка стовпців
        for (i in 0 until 3) {
            val color1 = buttons[i].tag as Int
            val color2 = buttons[i+3].tag as Int
            val color3 = buttons[i+6].tag as Int

            if (color1 == color2) return false
            if (color2 == color3) return false
        }
        return true
    }

    private fun checkWin() {
        val win = when (level) {
            1 -> checkLevel1()
            2 -> checkLevel2()
            3 -> checkLevel3()
            4 -> checkLevel4()
            else -> false}

        if (win) {

            AlertDialog.Builder(this)
                .setTitle("Рівень $level пройдено!")

                .setPositiveButton("Наступний рівень") { _, _ ->
                    if (level < 4) {
                        level++
                        startGame()
                    }
                }
                .setNeutralButton("Почати спочатку") { _, _ ->
                    level = 1
                    startGame()
                }
                .setNegativeButton("Вийти") { _, _ ->
                    finish()
                }
                .setCancelable(false)
                .show()
        }
    }
}