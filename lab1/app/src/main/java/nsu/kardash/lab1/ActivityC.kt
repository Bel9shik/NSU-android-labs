package nsu.kardash.lab1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ActivityC : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<LinearLayout>(R.id.rootLayout)
        val nextButton = findViewById<Button>(R.id.nextButton)

        root.setBackgroundColor(getColor(android.R.color.holo_green_dark))
        nextButton.text = "Перейти к экрану A"

        nextButton.setOnClickListener {
            Log.d("NAVIGATION", "C → A")
            startActivity(Intent(this, ActivityA::class.java))
        }
    }
}

