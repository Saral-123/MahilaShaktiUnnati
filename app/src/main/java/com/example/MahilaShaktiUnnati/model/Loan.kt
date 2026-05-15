package com.example.MahilaShaktiUnnati.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loans")

data class Loan(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val memberName: String,
    val loanAmount: Int,
    val interest: Int,
    val status: String
)