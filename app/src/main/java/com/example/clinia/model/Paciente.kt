package com.example.clinia.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pacientes")
data class Paciente(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val idade: Int,
    val telefone: String?,
    val cpf: String?,
    val email: String?,
    val endereco: String?,
    val cidade: String?,
    val observacoes: String?,
    val ativo: Boolean = true
)
