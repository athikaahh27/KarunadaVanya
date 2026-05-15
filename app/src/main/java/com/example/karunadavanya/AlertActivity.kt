package com.example.karunadavanya

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AlertActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alert)

        val animalInput = findViewById<EditText>(R.id.animalInput)
        val locationInput = findViewById<EditText>(R.id.locationInput)
        val sendAlertBtn = findViewById<Button>(R.id.sendAlertBtn)

        sendAlertBtn.setOnClickListener {

            val animal = animalInput.text.toString()
            val location = locationInput.text.toString()

            Toast.makeText(
                this,
                "Alert Sent: $animal at $location",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}