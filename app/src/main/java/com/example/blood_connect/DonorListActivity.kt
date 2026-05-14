package com.example.blood_connect

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.blood_connect.adapters.DonorAdapter
import com.example.blood_connect.models.Donor
import com.google.firebase.firestore.FirebaseFirestore

class DonorListActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DonorAdapter
    private val donorList = mutableListOf<Donor>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_donor_list)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = DonorAdapter(donorList)
        recyclerView.adapter = adapter

        FirebaseFirestore.getInstance()
            .collection("donors")
            .whereEqualTo("available", true)
            .get()
            .addOnSuccessListener { result ->

                donorList.clear()

                for (document in result) {
                    val donor = document.toObject(Donor::class.java)
                    donorList.add(donor)
                }

                adapter.notifyDataSetChanged()
            }
    }
}
