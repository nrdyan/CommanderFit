package com.example.commanderfit

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class WeeklyProgressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weekly_progress)

        val txtTotalKM = findViewById<TextView>(R.id.txtTotalKM)
        val txtRemainingKM = findViewById<TextView>(R.id.txtRemainingKM)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnHome = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnHome)

        btnHome.setOnClickListener {
            finish()
        }


        val sharedPreferences = getSharedPreferences(
            "CommanderFitData",
            MODE_PRIVATE
        )

        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val week = calendar.get(Calendar.WEEK_OF_YEAR)

        val weekKey = "runningKM_${year}_$week"

        val totalKM = sharedPreferences.getFloat(
            weekKey,
            0f
        )

        val targetKM = 15f

        val remainingKM =
            (targetKM - totalKM).coerceAtLeast(0f)

        val progress = (totalKM / targetKM * 100)
            .toInt()
            .coerceIn(0, 100)

        txtTotalKM.text = String.format(
            "%.1f / 15 KM",
            totalKM
        )

        txtRemainingKM.text = String.format(
            "Remaining: %.1f KM",
            remainingKM
        )

        progressBar.progress = progress
    }
}