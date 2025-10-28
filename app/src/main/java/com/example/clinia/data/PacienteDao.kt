package com.example.clinia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.clinia.model.Paciente

@Dao
interface PacienteDao {
    @Query("SELECT * FROM pacientes")
    fun getAll(): List<Paciente>

    @Query("SELECT * FROM pacientes WHERE id = :id LIMIT 1")
    fun getById(id: Int): Paciente?

    @Query("SELECT * FROM pacientes WHERE ativo = 1 ORDER BY nome ASC")
    fun getAtivos(): List<Paciente>

    @Query("SELECT * FROM pacientes WHERE ativo = 0 ORDER BY nome ASC")
    fun getInativos(): List<Paciente>

    @Insert
    fun insert(paciente: Paciente)

    @Update
    fun update(paciente: Paciente)

    @Query("UPDATE pacientes SET ativo = :ativo WHERE id = :id")
    fun atualizarStatus(id: Int, ativo: Boolean)

}