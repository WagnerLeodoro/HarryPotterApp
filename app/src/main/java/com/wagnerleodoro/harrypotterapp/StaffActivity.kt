package com.wagnerleodoro.harrypotterapp

import android.os.Bundle
import android.util.Log
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch


class StaffActivity : AppCompatActivity() {
    private lateinit var repository: CharRepository
    private lateinit var staffRecyclerView: RecyclerView
    private lateinit var staffAdapter: StaffAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_staff)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_actvity)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        staffRecyclerView = findViewById(R.id.rvStaff)
        staffRecyclerView.layoutManager = LinearLayoutManager(this)

        val apiService = ApiInstance.apiService
        repository = CharRepository(apiService)

        fetchStaff()
    }

    private fun fetchStaff() {
        lifecycleScope.launch {
            try {
                val response = repository.getStaff()
                if (response.isSuccessful) {
                   val staffResponse = response.body()
                    Log.d("Staff", "Staff: $staffResponse")
                    if (staffResponse != null) {
                       val staff = staffResponse.map { char ->
                           Staff(id = char.id, name = char.name, image = char.image)
                       }
                        staffAdapter = StaffAdapter(this@StaffActivity, staff)
                        staffRecyclerView.adapter = staffAdapter
                    }
                }
            } catch (e: Exception) {
                Log.d("Staff", "Exception fetching staff", e)
            }
        }
    }
}
