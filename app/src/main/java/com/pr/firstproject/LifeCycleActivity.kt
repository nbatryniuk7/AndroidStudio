package com.pr.firstproject

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LifeCycleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_life_cycle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnFinish = findViewById<Button>(R.id.btnFinish)

        btnFinish.setOnClickListener {
            finish()
        }

        onBackPressedDispatcher.addCallback(
            owner = this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    showAlert(
                        close = {
                            finish()
                        },
                    )
                }
            })
    }

    override fun onStart() {
        super.onStart()
        Log.d("Lifecycle", "Метод onStart викликано")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Lifecycle", "Метод onResume викликано")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Lifecycle", "Метод onPause викликано")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Lifecycle", "Метод onStop викликано")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lifecycle", "Метод onDestroy викликано")
    }


    fun showAlert(close: () -> Unit, size: Int? = null) {
        val builder = MaterialAlertDialogBuilder(this)
        builder.setTitle("Close app?")
        builder.setMessage("description")

        size?.let { sizeIt ->
            Log.d("size", sizeIt.toString())
        } ?: run {
            Log.d("size", "size is null")
        }

        builder.setPositiveButton("Discard") {dialog, which ->
            dialog.dismiss()
        }

        builder.setNegativeButton("Close") {dialog, which ->
            close()
        }
        builder.show()

    }
}