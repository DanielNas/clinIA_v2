package com.example.clinia

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment
import com.example.clinia.ui.inicio.InicioFragment
import com.example.clinia.ui.pacientes.PacientesFragment
import com.example.clinia.ui.agenda.AgendaFragment
import com.example.clinia.ui.financeiro.FinanceiroFragment
import com.example.clinia.ui.perfil.PerfilFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Fragment inicial
        replaceFragment(InicioFragment())

        // Listener do BottomNavigationView
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> replaceFragment(InicioFragment())
                R.id.nav_pacientes -> replaceFragment(PacientesFragment())
                R.id.nav_agenda -> replaceFragment(AgendaFragment())
                R.id.nav_financas -> replaceFragment(FinanceiroFragment())
                R.id.nav_perfil -> replaceFragment(PerfilFragment())
                else -> false
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.containerFragment, fragment)
            .commit()
    }
}

