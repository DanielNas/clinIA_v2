package com.example.clinia.ui.pacientes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.R
import com.example.clinia.data.AppDatabase

class InfoPacienteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info_paciente)

        val pacienteId = intent.getIntExtra("PACIENTE_ID", -1)
        val db = AppDatabase.getDatabase(this)
        val paciente = db.pacienteDao().getById(pacienteId)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloInfo)
        tvTitulo.text = "Informações Gerais - ${paciente?.nome ?: "Desconhecido"}"
    }
}
