package com.wagnerleodoro.harrypotterapp

import android.os.Bundle
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class StudentsByHouse : AppCompatActivity() {
    private lateinit var repository: CharRepository
    private lateinit var adapter: StudentsAdapter

    private lateinit var recyclerView: RecyclerView
    private lateinit var warning: TextView
    private lateinit var radioGroup: RadioGroup

    private val students = mutableListOf<Student>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_students_by_house)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.rvStudents)
        warning = findViewById(R.id.tvWarning)
        radioGroup = findViewById(R.id.radioGroup)

        recyclerView.layoutManager = LinearLayoutManager(this)

        val apiService = ApiInstance.apiService
        repository = CharRepository(apiService)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbGryffindor -> fetchStudentsByHouse("gryffindor")
                R.id.rbRevenclaw -> fetchStudentsByHouse("ravenclaw")
                R.id.rbHufflepuff -> fetchStudentsByHouse("hufflepuff")
                R.id.rbSlytherin -> fetchStudentsByHouse("slytherin")
                R.id.rbAll -> fetchAllStudents()
            }
        }
        fetchAllStudents()
    }

    private fun fetchAllStudents() {
        lifecycleScope.launch {
            try {
                val response = repository.getCharacters()
                val studentsResponse = response.body()
                if (response.isSuccessful) {
                    if (studentsResponse != null) {
                        val students = studentsResponse.map { student ->
                            Student(
                                id = student.id,
                                name = student.name,
                                image = student.image,
                                isStudent = student.hogwartsStudent,
                                house = student.house
                            )
                        }.filter { it.isStudent }
                        warning.text = "Todos os estudantes"
                        adapter = StudentsAdapter(this@StudentsByHouse, students)
                        recyclerView.adapter = adapter
                    } else {
                        warning.text = "Erro ao buscar estudantes"
                    }
                }
            } catch (e: Exception) {
                warning.text = "Erro ao buscar estudantes"
            }
        }
    }

    private fun fetchStudentsByHouse(house: String) {
        lifecycleScope.launch {
            try {
                val response = repository.getStudents(house)
                val studentsResponse = response.body()
                if (response.isSuccessful) {
                    if (studentsResponse != null) {
                        val students = studentsResponse.map { student ->
                            Student(
                                id = student.id,
                                name = student.name,
                                image = student.image,
                                isStudent = student.isStudent,
                                house = student.house
                            )
                        }
                        warning.text = "Alunos de $house"
                        adapter = StudentsAdapter(this@StudentsByHouse, students)
                        recyclerView.adapter = adapter
                    }
                }
            } catch (e: Exception) {
                warning.text = "Erro ao buscar estudantes"
            }
        }
    }
}