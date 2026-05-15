package com.example.MahilaShaktiUnnati.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "savings")

data class Savings(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val memberName: String,
    val amount: Int
)