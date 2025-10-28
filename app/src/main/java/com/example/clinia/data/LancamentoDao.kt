package com.example.clinia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.clinia.model.Lancamento

@Dao
interface LancamentoDao {
    @Query("SELECT * FROM lancamentos")
    fun getAll(): List<Lancamento>

    @Insert
    fun insert(lancamento: Lancamento)
}