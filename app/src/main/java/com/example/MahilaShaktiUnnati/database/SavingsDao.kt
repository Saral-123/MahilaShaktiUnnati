package com.example.MahilaShaktiUnnati.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.MahilaShaktiUnnati.model.Savings

@Dao
interface SavingsDao {

    @Insert
    suspend fun insertSavings(savings: Savings)

    @Query("SELECT * FROM savings")
    suspend fun getAllSavings(): List<Savings>

    @Query("SELECT SUM(amount) FROM savings")
    suspend fun getTotalSavings(): Int?
}