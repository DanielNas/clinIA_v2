package com.example.clinia.ui.agenda

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.data.AppDatabase
import com.example.clinia.model.Compromisso

class AgendaActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CompromissosAdapter
    private lateinit var db: AppDatabase
    private lateinit var compromissosList: MutableList<Compromisso>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agenda)

        db = AppDatabase.getDatabase(this)
        compromissosList = db.compromissoDao().getAll().toMutableList()

        recyclerView = findViewById(R.id.recyclerCompromissos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CompromissosAdapter(compromissosList)
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAddCompromisso).setOnClickListener {
            showAddCompromissoDialog()
        }
    }

    private fun showAddCompromissoDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_compromisso, null)
        val etPaciente = dialogView.findViewById<EditText>(R.id.etPaciente)
        val etTipo = dialogView.findViewById<EditText>(R.id.etTipoAtendimento)
        val etHora = dialogView.findViewById<EditText>(R.id.etHorario)

        AlertDialog.Builder(this)
            .setTitle("Adicionar Compromisso")
            .setView(dialogView)
            .setPositiveButton("Adicionar") { _, _ ->
                val compromisso = Compromisso(
                    paciente = etPaciente.text.toString(),
                    tipoAtendimento = etTipo.text.toString(),
                    horario = etHora.text.toString()
                )
                db.compromissoDao().insert(compromisso)
                compromissosList.add(compromisso)
                adapter.notifyItemInserted(compromissosList.size - 1)
                Toast.makeText(this, "Compromisso adicionado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}