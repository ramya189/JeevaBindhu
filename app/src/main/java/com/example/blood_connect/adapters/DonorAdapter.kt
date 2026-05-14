package com.example.blood_connect.adapters
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.blood_connect.R
import com.example.blood_connect.models.Donor

class DonorAdapter (private val donorList: List<Donor>) :
    RecyclerView.Adapter<DonorAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvBlood: TextView = view.findViewById(R.id.tvBlood)
        val tvLocation: TextView = view.findViewById(R.id.tvLocation)
        val btnComing: Button = view.findViewById(R.id.btnComing)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.donor_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = donorList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val donor = donorList[position]

        holder.tvName.text = donor.name
        holder.tvBlood.text = "Blood Group: ${donor.bloodGroup}"
        holder.tvLocation.text = "Location: ${donor.location}"

        holder.btnComing.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "${donor.name} is coming",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}



