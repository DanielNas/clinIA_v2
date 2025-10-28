package com.example.clinia.ui.pacientes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.R
import com.example.clinia.data.AppDatabase

class ProntuarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_prontuario)

        val pacienteId = intent.getIntExtra("PACIENTE_ID", -1)
        val db = AppDatabase.getDatabase(this)
        val paciente = db.pacienteDao().getById(pacienteId)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloProntuario)
        tvTitulo.text = "Prontuário de ${paciente?.nome ?: "Desconhecido"}"
    }
}
