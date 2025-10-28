package com.example.clinia.ui.pacientes.detalhes

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class PacienteDetalhesAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ProntuarioFragment()
            //1 -> AtestadosFragment()
            //2 -> AltaFragment()
            else -> InfoFragment()
        }
    }
}
