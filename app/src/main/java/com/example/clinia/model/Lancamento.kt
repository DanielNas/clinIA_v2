package com.example.clinia.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lancamentos")
data class Lancamento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String, // Entrada ou Saída
    val categoria: String,
    val valor: Double,
    val data: String,
    val descricao: String?
)
