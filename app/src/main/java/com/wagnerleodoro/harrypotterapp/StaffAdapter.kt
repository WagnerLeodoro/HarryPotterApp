package com.wagnerleodoro.harrypotterapp

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class StaffAdapter(private val context: Context, private val staff: List<Staff>) : RecyclerView.Adapter<StaffAdapter.StaffViewHolder>() {
    inner class StaffViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val staffName: TextView = itemView.findViewById(R.id.tvStaffName)
        val staffImage: ImageView = itemView.findViewById(R.id.ivStaff)

        fun bind(staff: Staff) {
            staffName.text = staff.name ?: "Unknown"
            val imageUrl = staff.image
            if (!imageUrl.isNullOrEmpty()) {
                Picasso.get().load(imageUrl).into(staffImage)
            } else {
                staffImage.setImageResource(R.drawable.hp_hat)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StaffViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.staff_item, parent, false)
        return StaffViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StaffViewHolder,
        position: Int
    ) {
        val char = staff[position]
        Log.d("StaffAdapter", "Binding item at position: $position, name: ${char.name}, image: ${char.image}")
        holder.bind(char)
    }

    override fun getItemCount(): Int = staff.size
}