package com.wagnerleodoro.harrypotterapp

import android.content.Context
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.squareup.picasso.Picasso

class SpinnerManager(
    private val context: Context,
    private val spinner: Spinner,
    private val listener: CharsActivity,
) {
    interface SpinnerItemSelectedListener {
        fun onItemSelected(selectedChar: Char)
    }

    private var charList: List<Char> = emptyList()

    fun setupSpinner(characters: List<Char>) {
        charList = characters
        val charName = characters.map { it.name }

        val adapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, charName)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object :AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedChar = charList[position]
                listener.onItemSelected(selectedChar)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Handle the case where nothing is selected (optional)
            }
        }
    }
}