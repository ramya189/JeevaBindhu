package com.example.blood_connect

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.blood_connect.models.Donor
import com.google.firebase.firestore.FirebaseFirestore
class RegisterActivity : AppCompatActivity() {
    private lateinit var db: FirebaseFirestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        db = FirebaseFirestore.getInstance()

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etBlood = findViewById<EditText>(R.id.etBlood)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etLocation = findViewById<EditText>(R.id.etLocation)

        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val donor = Donor(
                name = etName.text.toString(),
                phone = etPhone.text.toString(),
                bloodGroup = etBlood.text.toString(),
                age = etAge.text.toString().toInt(),
                location = etLocation.text.toString(),
                available = true,
                lastDonationDate = 0L
            )

            db.collection("donors")
                .add(donor)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Donor Registered",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }

                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }
}