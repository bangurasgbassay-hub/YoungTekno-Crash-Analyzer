package com.youngtekno.crashanalyzer

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var projectionManager: MediaProjectionManager

    companion object {
        private const val SCREEN_CAPTURE_REQUEST = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        projectionManager = getSystemService(
            Context.MEDIA_PROJECTION_SERVICE
        ) as MediaProjectionManager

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
                statusText.text = "Waiting for screen-capture permission..."
                startActivityForResult(
                    projectionManager.createScreenCaptureIntent(),
                    SCREEN_CAPTURE_REQUEST
                )
            }
        }

        val stopButton = Button(this).apply {
            text = "STOP MONITORING"
            setOnClickListener {
                stopService(
                    Intent(this@MainActivity, ScreenMonitorService::class.java)
                )
                statusText.text = "Status: Not monitoring"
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
        layout.addView(stopButton)
        layout.addView(notice)

        setContentView(layout)
    }

    @Deprecated("Deprecated in Android API 30; retained for compatibility")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == SCREEN_CAPTURE_REQUEST) {
            if (resultCode == RESULT_OK && data != null) {
                val serviceIntent = Intent(
                    this,
                    ScreenMonitorService::class.java
                ).apply {
                    putExtra("resultCode", resultCode)
                    putExtra("data", data)
                }

                startForegroundService(serviceIntent)
                statusText.text = "Status: Screen capture starting"
            } else {
                statusText.text = "Status: Screen capture permission denied"
            }
        }
    }
}
