package nsu.kardash.lab1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ActivityA : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("NAVIGATION", "Activity A created")

        val root = findViewById<LinearLayout>(R.id.rootLayout)
        val nextButton = findViewById<Button>(R.id.nextButton)

        root.setBackgroundColor(getColor(android.R.color.holo_blue_light))
        nextButton.text = "Перейти к экрану B"

        nextButton.setOnClickListener {
            Log.d("NAVIGATION", "A → B")
            startActivity(Intent(this, ActivityB::class.java))
        }
    }

    override fun onBackPressed() {
        Log.d("NAVIGATION", "Назад на A — выходим из приложения")
        finishAffinity()
    }
}
