package com.example.MahilaShaktiUnnati.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.MahilaShaktiUnnati.model.Member

@Dao
interface MemberDao {

    @Insert
    suspend fun insertMember(member: Member)

    @Query("SELECT * FROM members")
    suspend fun getAllMembers(): List<Member>

    @Update
    suspend fun updateMember(member: Member)

    @Delete
    suspend fun deleteMember(member: Member)
}