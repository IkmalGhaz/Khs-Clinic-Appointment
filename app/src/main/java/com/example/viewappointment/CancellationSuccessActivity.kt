package com.example.viewappointment

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class CancellationSuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cancellation_success)

        findViewById<Button>(R.id.button_ok).setOnClickListener {
            // Finish this activity and return to the main stack
            finish()
        }
    }
}
