package com.example.MahilaShaktiUnnati.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.MahilaShaktiUnnati.model.Loan
import androidx.room.Update
import androidx.room.Delete

@Dao
interface LoanDao {

    @Insert
    suspend fun insertLoan(loan: Loan)

    @Query("SELECT * FROM loans")
    suspend fun getAllLoans(): List<Loan>

    @Update
    suspend fun updateLoan(loan: Loan)

    @Delete
    suspend fun deleteLoan(loan: Loan)
}