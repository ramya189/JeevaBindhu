package com.example.blood_connect

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.example.blood_connect.models.EmergencyPost
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore
class EmergencyActivity : AppCompatActivity() {
    private lateinit var db: FirebaseFirestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency)
        db = FirebaseFirestore.getInstance()

        val etHospital = findViewById<EditText>(R.id.etHospital)
        val etPatient = findViewById<EditText>(R.id.etPatient)
        val etBloodGroup = findViewById<EditText>(R.id.etBloodGroup)
        val etArea = findViewById<EditText>(R.id.etArea)
        val btnAlert = findViewById<Button>(R.id.btnAlert)

        btnAlert.setOnClickListener {

            val post = EmergencyPost(
                hospitalName = etHospital.text.toString(),
                patientName = etPatient.text.toString(),
                bloodGroup = etBloodGroup.text.toString(),
                location = etArea.text.toString(),
                postedBy = "Hospital Staff"
            )

            db.collection("emergencies")
                .add(post)
                .addOnSuccessListener {
                    Toast.makeText(this, "Emergency Alert Sent", Toast.LENGTH_SHORT).show()
                }
        }
    }
}

