package nsu.kardash.lab1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ActivityB : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("NAVIGATION", "Activity B created")

        val root = findViewById<LinearLayout>(R.id.rootLayout)
        val nextButton = findViewById<Button>(R.id.nextButton)

        root.setBackgroundColor(getColor(android.R.color.holo_purple))
        nextButton.text = "Перейти к экрану C"

        nextButton.setOnClickListener {
            Log.d("NAVIGATION", "B → C")
            startActivity(Intent(this, ActivityC::class.java))
        }
    }
}