package com.example.clinia.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.R
import com.example.clinia.ui.agenda.AgendaActivity
import com.example.clinia.ui.configuracoes.ConfiguracoesActivity
import com.example.clinia.ui.financeiro.FinanceiroActivity
import com.example.clinia.ui.pacientes.PacientesActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        findViewById<Button>(R.id.btnPacientes).setOnClickListener {
            startActivity(Intent(this, PacientesActivity::class.java))
        }
        findViewById<Button>(R.id.btnFinanceiro).setOnClickListener {
            startActivity(Intent(this, FinanceiroActivity::class.java))
        }
        findViewById<Button>(R.id.btnAgenda).setOnClickListener {
            startActivity(Intent(this, AgendaActivity::class.java))
        }
        findViewById<Button>(R.id.btnConfiguracoes).setOnClickListener {
            startActivity(Intent(this, ConfiguracoesActivity::class.java))
        }
    }
}
