package com.example.clinia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.clinia.model.Compromisso

@Dao
interface CompromissoDao {
    @Query("SELECT * FROM compromissos")
    fun getAll(): List<Compromisso>

    @Insert
    fun insert(compromisso: Compromisso)
}