package com.wagnerleodoro.harrypotterapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.squareup.picasso.Picasso
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.chip.Chip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CharsActivity : AppCompatActivity(), SpinnerManager.SpinnerItemSelectedListener {
    private lateinit var spinnerManager: SpinnerManager
    private lateinit var repository: CharRepository
    private lateinit var spinner: Spinner
    private lateinit var goBack: Chip

    private lateinit var tvCharName: TextView
    private lateinit var imageView: ImageView
    private lateinit var etSpecie: EditText
    private lateinit var etGender: EditText
    private lateinit var etHouse: EditText
    private lateinit var etDob: EditText
    private lateinit var etAncestry: EditText
    private lateinit var cbIsWizard: CheckBox
    private lateinit var cbIsNotWizard: CheckBox
    private lateinit var cbIsStudent: CheckBox
    private lateinit var cbIsNotStudent: CheckBox

    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.chars)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        goBack = findViewById(R.id.chipBtnBack)
        goBack.setOnClickListener {
            finish()
        }
        tvCharName = findViewById(R.id.tvCharName)
        imageView = findViewById(R.id.imageView)
        etSpecie = findViewById(R.id.etSpecie)
        etGender = findViewById(R.id.etGender)
        etHouse = findViewById(R.id.etHouse)
        etDob = findViewById(R.id.etDob)
        etAncestry = findViewById(R.id.etAncestry)
        cbIsWizard = findViewById(R.id.cbIsWizard)
        cbIsNotWizard = findViewById(R.id.cbIsNotWizard)
        cbIsStudent = findViewById(R.id.cbIsStudent)
        cbIsNotStudent = findViewById(R.id.cbIsNotStudent)

        etSpecie.isEnabled = false
        etGender.isEnabled = false
        etHouse.isEnabled = false
        etDob.isEnabled = false
        etAncestry.isEnabled = false

        spinner = findViewById(R.id.spinner)
        progressBar = findViewById(R.id.progressBar)

        val apiService = ApiInstance.apiService
        repository = CharRepository(apiService)
        spinnerManager = SpinnerManager(this, spinner, this)

        fetchCharacters()
    }

    private fun fetchCharacters() {
        lifecycleScope.launch {
            try {
                val response = repository.getCharacters()
                if (response.isSuccessful) {
                    val characters = response.body()
                    Log.d("Chars", "Characters: $characters")
                    if (characters != null) {
                        spinnerManager.setupSpinner(characters)
                    }
                } else {
                    Log.e("Chars", "Error fetching characters: ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("Chars", "Exception fetching characters", e)
            }
        }
    }

    override fun onItemSelected(selectedChar: Char) {
        tvCharName.text = selectedChar.name
        Picasso.get().load(selectedChar.image).into(imageView)
        etSpecie.setText(selectedChar.species)
        etGender.setText(selectedChar.gender)
        etHouse.setText(selectedChar.house)
        etDob.setText(selectedChar.dateOfBirth)
        etAncestry.setText(selectedChar.ancestry)
        cbIsWizard.isChecked = selectedChar.wizard
        cbIsNotWizard.isChecked = !selectedChar.wizard
        cbIsStudent.isChecked = selectedChar.hogwartsStudent
        cbIsNotStudent.isChecked = !selectedChar.hogwartsStudent
    }
//    private fun showProgressBar() {
//        progressBar.visibility = View.VISIBLE
//        charContent.visibility = View.GONE
//    }
//
//    private fun hideProgressBar() {
//        progressBar.visibility = View.GONE
//        charContent.visibility = View.VISIBLE
//    }
}