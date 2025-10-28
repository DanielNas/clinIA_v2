package com.example.clinia.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "compromissos")
data class Compromisso(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val paciente: String,
    val tipoAtendimento: String,
    val horario: String
)
