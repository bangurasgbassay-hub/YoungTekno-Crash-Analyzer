package com.youngtekno.crashanalyzer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(12, 18, 32))
        }

        val title = TextView(this).apply {
            text = "YOUNGTEKNO\nCRASH ANALYZER"
            textSize = 27f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "AVIATOR SCREEN MONITOR"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(0, 210, 170))
        }

        statusText = TextView(this).apply {
            text = "Status: Not monitoring"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(0, 35, 0, 35)
        }

        val monitorButton = Button(this).apply {
            text = "START SCREEN MONITOR"
            setOnClickListener {
                statusText.text = "Status: Monitor setup coming next"
            }
        }

        val notice = TextView(this).apply {
            text = "This app records visible game information. It cannot predict hidden crash outcomes or guarantee winnings."
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
            setPadding(0, 35, 0, 0)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(statusText)
        layout.addView(monitorButton)
        layout.addView(notice)

        setContentView(layout)
    }
}
