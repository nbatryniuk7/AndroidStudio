package com.pr.firstproject

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class ColorGameActivity : AppCompatActivity() {
    private lateinit var buttons: Array<Button>
    private var level = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_color_game)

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

    private fun checkWin() {
        val win = when (level) {
            1 -> checkLevel1()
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