package com.wagnerleodoro.harrypotterapp

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class StudentsAdapter(
    val context: Context,
    private val students: List<Student>
): RecyclerView.Adapter<StudentsAdapter.StudentsViewHolder>() {
    inner class StudentsViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val studentName: TextView = itemView.findViewById(R.id.tvStaffName)
        val studentImage: ImageView = itemView.findViewById(R.id.ivStaff)

        fun bind(student: Student) {
            studentName.text = student.name ?: "Unknown"
            val imageUrl = student.image
            if (!imageUrl.isNullOrEmpty()) {
                Picasso.get().load(imageUrl).into(studentImage)
            } else {
                studentImage.setImageResource(R.drawable.characters)
            }
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentsViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.staff_item, parent, false)
        return StudentsViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StudentsViewHolder,
        position: Int
    ) {
        val student = students[position]
        holder.bind(student)
    }

    override fun getItemCount(): Int = students.size
}