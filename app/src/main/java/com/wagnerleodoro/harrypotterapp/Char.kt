package com.wagnerleodoro.harrypotterapp

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Wand(
    val wood: String,
    val core: String,
    val length: Double
): Parcelable

@Parcelize
data class Char(
    val id: String,
    val image: String,
    val name: String,
    @SerializedName("alternate_names") val alternateNames: List<String>,
    val species: String,
    val gender: String,
    val house: String?,
    @SerializedName("dateOfBirth") val dateOfBirth: String?,
    @SerializedName("yearOfBirth") val yearOfBirth: Int?,
    val wizard: Boolean,
    val ancestry: String?,
    @SerializedName("eyeColour") val eyeColor: String?,
    @SerializedName("hairColour") val hairColor: String?,
    val wand: Wand?,
    val patronus: String?,
    @SerializedName("hogwartsStudent") val hogwartsStudent: Boolean,
    @SerializedName("hogwartsStaff") val hogwartsStaff: Boolean,
    val actor: String?,
    @SerializedName("alternate_actors") val alternateActors: List<String>,
    val alive: Boolean,
) : Parcelable
