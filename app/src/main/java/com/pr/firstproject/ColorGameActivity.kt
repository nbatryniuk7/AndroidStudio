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
        val yellow = getColor(R.color.yellow)
        val red = getColor(R.color.red)
        val green = getColor(R.color.green)

        for (i in buttons.indices) {
            val column = i % 3
            val color = buttons[i].tag as Int

            if (column == 0 && color != yellow) return false
            if (column == 1 && color != red) return false
            if (column == 2 && color != green) return false
        }
        return true
    }

    private fun checkLevel3(): Boolean {
        val red = getColor(R.color.red)
        var index = 0

        // 5 рядків
        for (row in 0 until 5) {
            var redCount = 0

            // у кожному рядку 3 кнопки
            for (col in 0 until 3) {
                val color = buttons[index].tag as Int
                if (color == red) {
                    redCount++
                }
                index++
            }

            // якщо не 1 червона, рівень не пройдено
            if (redCount != 1) {
                return false
            }
        }
        return true
    }

    private fun checkLevel4(): Boolean {
        for (i in 0 until buttons.size) {
            val currentColor = buttons[i].tag as Int

            // перевірка правої кнопки
            if ((i + 1) % 3 != 0) {   // якщо це не кінець рядка
                val rightColor = buttons[i + 1].tag as Int
                if (currentColor == rightColor) {
                    return false
                }
            }

            // перевірка нижньої кнопки
            if (i + 3 < buttons.size) {
                val bottomColor = buttons[i + 3].tag as Int
                if (currentColor == bottomColor) {
                    return false
                }
            }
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