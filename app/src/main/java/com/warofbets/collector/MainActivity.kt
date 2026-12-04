
package com.warofbets.collector

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(20, 25, 35))
        }

        val title = TextView(this).apply {
            text = "WarOfBetsCollector"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = "Статус: ожидание запуска"
            textSize = 16f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
            setPadding(0, 40, 0, 40)
        }

        val startButton = Button(this).apply {
            text = "НАЧАТЬ СБОР"
            setOnClickListener {
                statusText.text =
                    "Ожидание разрешения на захват экрана"
            }
        }

        val stopButton = Button(this).apply {
            text = "ОСТАНОВИТЬ"
            setOnClickListener {
                statusText.text = "Статус: остановлено"
            }
        }

        layout.addView(title)
        layout.addView(statusText)
        layout.addView(startButton)
        layout.addView(stopButton)

        setContentView(layout)
    }
}
