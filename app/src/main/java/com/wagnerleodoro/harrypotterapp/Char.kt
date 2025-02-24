package com.wagnerleodoro.harrypotterapp

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Char(
    val id: String,
    val image: String?,
    val name: String,
    val species: String?,
    val gender: String?,
    val house: String?,
    @SerializedName("dateOfBirth") val dateOfBirth: String?,
    val wizard: Boolean,
    val ancestry: String?,
    @SerializedName("hogwartsStudent") val hogwartsStudent: Boolean,
    @SerializedName("hogwartsStaff") val hogwartsStaff: Boolean,
) : Parcelable
