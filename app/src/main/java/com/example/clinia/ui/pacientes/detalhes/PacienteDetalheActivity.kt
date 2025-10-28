package com.example.clinia.ui.pacientes.detalhes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.clinia.R
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class PacienteDetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_paciente_detalhes)

        val nome = intent.getStringExtra("nome") ?: "Paciente"
        findViewById<android.widget.TextView>(R.id.tvNomePaciente).text = nome

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        val adapter = PacienteDetalhesAdapter(this)
        viewPager.adapter = adapter

        val tabTitles = listOf("Prontuário", "Atestados", "Alta", "Informações")

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }
}
