package com.example.MahilaShaktiUnnati.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "members")
data class Member(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,
    val age: String,
    val phone: String,
    val gender: String,
    val occupation: String,
    val address: String,
    val joiningDate: String
)