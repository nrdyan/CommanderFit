package com.example.commanderfit

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class RecordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record)

        val spActivity = findViewById<Spinner>(R.id.spActivity)
        val etValue = findViewById<EditText>(R.id.etValue)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val btnHome = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnHome)

        btnHome.setOnClickListener {
            finish()
        }

        val activities = arrayOf(
            "Running",
            "Push-up",
            "Sit-up",
            "Half-squat",
            "Plank"
        )

        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            activities
        ) {
            override fun getView(
                position: Int,
                convertView: android.view.View?,
                parent: android.view.ViewGroup
            ): android.view.View {
                val view = super.getView(position, convertView, parent)
                val text = view as android.widget.TextView

                text.setTextColor(android.graphics.Color.parseColor("#17345B"))
                text.textSize = 16f

                return view
            }

            override fun getDropDownView(
                position: Int,
                convertView: android.view.View?,
                parent: android.view.ViewGroup
            ): android.view.View {

                val text = super.getDropDownView(
                    position,
                    convertView,
                    parent
                ) as android.widget.TextView

                text.setTextColor(
                    android.graphics.Color.parseColor("#17345B")
                )

                text.setBackgroundColor(
                    android.graphics.Color.WHITE
                )

                text.textSize = 16f
                text.setPadding(20, 20, 20, 20)

                return text
            }
        }

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spActivity.adapter = adapter

        btnSave.setOnClickListener {

            val activity = spActivity.selectedItem.toString()
            val valueText = etValue.text.toString().trim()

            if (valueText.isEmpty()) {
                etValue.error = "Please enter a value"
                return@setOnClickListener
            }

            val value = valueText.toDoubleOrNull()

            if (value == null || value <= 0) {
                etValue.error = "Please enter a valid number"
                return@setOnClickListener
            }

            val sharedPreferences = getSharedPreferences(
                "CommanderFitData",
                MODE_PRIVATE
            )

            val editor = sharedPreferences.edit()

            // Save latest record
            editor.putString("activity", activity)
            editor.putString("value", valueText)
            editor.putLong(
                "savedTime",
                System.currentTimeMillis()
            )

            // Calculate weekly running distance
            if (activity == "Running") {

                val calendar = Calendar.getInstance()
                val year = calendar.get(Calendar.YEAR)
                val week = calendar.get(Calendar.WEEK_OF_YEAR)

                val weekKey = "runningKM_${year}_$week"

                val currentKM = sharedPreferences.getFloat(
                    weekKey,
                    0f
                )

                val updatedKM = currentKM + value.toFloat()

                editor.putFloat(weekKey, updatedKM)
            }

            editor.apply()

            Toast.makeText(
                this,
                "Record saved successfully!",
                Toast.LENGTH_LONG
            ).show()

            etValue.text.clear()
        }
    }
}
