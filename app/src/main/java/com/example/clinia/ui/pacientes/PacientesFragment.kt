package com.example.clinia.ui.pacientes

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.data.AppDatabase
import com.example.clinia.model.Paciente

class PacientesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PacientesAdapter
    private lateinit var db: AppDatabase
    private lateinit var pacientesList: MutableList<Paciente>
    private lateinit var spinnerFiltro: Spinner

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_pacientes, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())
        pacientesList = db.pacienteDao().getAll().toMutableList()

        recyclerView = view.findViewById(R.id.recyclerPacientes)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = PacientesAdapter(requireContext(), pacientesList)
        recyclerView.adapter = adapter

        spinnerFiltro = view.findViewById(R.id.spinnerFiltro)
        val opcoes = arrayOf("Todos", "Ativos", "Inativos")
        val adapterFiltro = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, opcoes)
        adapterFiltro.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFiltro.adapter = adapterFiltro

        spinnerFiltro.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
                when (position) {
                    0 -> atualizarLista("todos")
                    1 -> atualizarLista("ativos")
                    2 -> atualizarLista("inativos")
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        // Botão para adicionar paciente
        view.findViewById<Button>(R.id.btnAddPaciente).setOnClickListener {
            val intent = Intent(requireContext(), PacienteFormActivity::class.java)
            startActivity(intent)
        }
    }

    private fun atualizarLista(filtro: String) {
        pacientesList.clear()
        val novosPacientes = when (filtro) {
            "ativos" -> db.pacienteDao().getAtivos()
            "inativos" -> db.pacienteDao().getInativos()
            else -> db.pacienteDao().getAll()
        }
        pacientesList.addAll(novosPacientes)
        adapter.notifyDataSetChanged()
    }

    override fun onResume() {
        super.onResume()
        // Recarrega a lista quando volta do formulário
        spinnerFiltro.selectedItemPosition.let {
            when (it) {
                0 -> atualizarLista("todos")
                1 -> atualizarLista("ativos")
                2 -> atualizarLista("inativos")
            }
        }
    }
}
