package com.example.commanderfit

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SavedResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_result)

        val tvActivity = findViewById<TextView>(R.id.tvActivity)
        val tvValue = findViewById<TextView>(R.id.tvValue)
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val preferences = getSharedPreferences(
            "CommanderFitData",
            MODE_PRIVATE
        )

        val activity = preferences.getString("activity", null)
        val value = preferences.getString("value", null)
        val savedTime = preferences.getLong("savedTime", 0L)

        if (activity != null && value != null) {
            tvActivity.text = "Activity: $activity"
            tvValue.text = "Value: $value"

            val date = SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
            ).format(Date(savedTime))

            tvDate.text = "Saved on: $date"
        } else {
            tvActivity.text = "No record found"
            tvValue.text = "Please record an activity first."
            tvDate.text = ""
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}