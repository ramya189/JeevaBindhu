package com.example.blood_connect
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class EligibilityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eligibility)

        val tvDate = findViewById<TextView>(R.id.tvDate)

        val calendar = Calendar.getInstance()

        // Add 90 days after donation
        calendar.add(Calendar.DAY_OF_YEAR, 90)

        val formatter = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale.getDefault()
        )

        tvDate.text =
            "Eligible Again On: ${formatter.format(calendar.time)}"
    }
}