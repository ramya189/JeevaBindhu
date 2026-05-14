package com.example.blood_connect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnRegister =
            findViewById<Button>(R.id.btnRegister)

        val btnEmergency =
            findViewById<Button>(R.id.btnEmergency)

        val btnDonors =
            findViewById<Button>(R.id.btnDonors)

        btnRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }

        btnEmergency.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EmergencyActivity::class.java
                )
            )
        }

        btnDonors.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DonorListActivity::class.java
                )
            )
        }
    }
}