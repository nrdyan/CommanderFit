package com.example.commanderfit

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val btnHome = findViewById<MaterialButton>(R.id.btnHome)

        btnHome.setOnClickListener {
            finish()
        }
    }
}