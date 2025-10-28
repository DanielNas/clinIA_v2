package com.example.clinia.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.clinia.model.Compromisso
import com.example.clinia.model.Lancamento
import com.example.clinia.model.Paciente

@Database(entities = [Paciente::class, Lancamento::class, Compromisso::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pacienteDao(): PacienteDao
    abstract fun lancamentoDao(): LancamentoDao
    abstract fun compromissoDao(): CompromissoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "clinIA_database"
                ).allowMainThreadQueries() // Para MVP simples
                    .fallbackToDestructiveMigration() // Descartar o banco antigo e recriar do zero
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}