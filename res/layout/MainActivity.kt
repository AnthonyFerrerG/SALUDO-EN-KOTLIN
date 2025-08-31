package com.example.saludoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val btnGreet = findViewById<Button>(R.id.btnGreet)
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)

        btnGreet.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isNotEmpty()) {
                tvGreeting.text = "¡Hola, $name!"
            } else {
                tvGreeting.text = "¡Hola!"
            }
        }
    }
}
