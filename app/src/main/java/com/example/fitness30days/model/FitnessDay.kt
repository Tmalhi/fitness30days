package com.example.fitness30days.model

import androidx.annotation.DrawableRes

data class FitnessDay(
    val day: Int,
    val title: String,
    val shortDescription: String,
    val longDescription: String,
    @DrawableRes val imageRes: Int
)