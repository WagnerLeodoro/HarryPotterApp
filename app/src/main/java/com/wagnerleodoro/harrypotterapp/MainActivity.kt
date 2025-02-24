package com.wagnerleodoro.harrypotterapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.chip.Chip

class MainActivity : AppCompatActivity() {
    private lateinit var chipBtnChar: Chip
    private lateinit var chipBtnStaff: Chip
    private lateinit var chipBtnHouse: Chip
    private lateinit var chipBtnExt: Chip

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.staff_actvity)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        chipBtnChar = findViewById(R.id.chipBtnChar)
        chipBtnChar.setOnClickListener {
            val intent = Intent(this, CharsActivity::class.java)
            startActivity(intent)
        }

        chipBtnStaff = findViewById(R.id.chipBtnStaff)
        chipBtnStaff.setOnClickListener {
            val intent = Intent(this, StaffActivity::class.java)
            startActivity(intent)
        }

        chipBtnHouse = findViewById(R.id.chipBtnHouse)
        chipBtnHouse.setOnClickListener {
            val intent = Intent(this, StudentsByHouse::class.java)
            startActivity(intent)
        }

        chipBtnExt = findViewById(R.id.chipBtnExt)
        chipBtnExt.setOnClickListener {
            finish()
        }
    }
}