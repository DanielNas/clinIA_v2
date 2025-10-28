package com.example.clinia.ui.agenda

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.clinia.R

class AgendaFragment : Fragment(R.layout.fragment_agenda) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btnAddCompromisso)?.setOnClickListener {
        // Abrir formulário de agendamento
        }
    }
}