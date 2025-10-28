package com.example.clinia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.clinia.model.Paciente

@Dao
interface PacienteDao {
    @Query("SELECT * FROM pacientes")
    fun getAll(): List<Paciente>

    @Insert
    fun insert(paciente: Paciente)
}