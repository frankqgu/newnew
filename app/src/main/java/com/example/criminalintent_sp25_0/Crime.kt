package com.example.criminalintent_sp25_0

import java.util.Date
import java.util.UUID

data class Crime(
    val id : UUID,
    val title : String,
    val date : Date,
    val isSolved : Boolean
)