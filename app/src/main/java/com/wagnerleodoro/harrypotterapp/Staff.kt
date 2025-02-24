package com.wagnerleodoro.harrypotterapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Staff(
    val id: String,
    val name: String?,
    val image: String?
): Parcelable
