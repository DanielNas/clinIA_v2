package com.example.clinia.ui.inicio

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.clinia.R

class InicioFragment : Fragment(R.layout.fragment_inicio) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Exemplo de botão "Adicionar item" na Home
        val btnAdicionarConsulta = view.findViewById<Button>(R.id.btnAdicionarConsulta)
        btnAdicionarConsulta?.setOnClickListener {
            // Ação ao clicar no botão
            Toast.makeText(requireContext(), "Adicionar item clicado", Toast.LENGTH_SHORT).show()
        }

        // Exemplo de botão "Abrir agenda"
        val btnAbrirAgenda = view.findViewById<Button>(R.id.btnAbrirAgenda)
        btnAbrirAgenda?.setOnClickListener {
            // Ação ao abrir agenda
            Toast.makeText(requireContext(), "Abrir agenda clicado", Toast.LENGTH_SHORT).show()
        }

        // Se houver outros botões, adicione aqui da mesma forma
    }
}
