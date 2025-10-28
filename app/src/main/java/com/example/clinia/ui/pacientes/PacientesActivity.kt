package com.example.clinia.ui.pacientes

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
import com.example.clinia.model.Paciente

class PacientesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PacientesAdapter
    private lateinit var db: AppDatabase
    private lateinit var pacientesList: MutableList<Paciente>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pacientes)

        db = AppDatabase.getDatabase(this)
        pacientesList = db.pacienteDao().getAll().toMutableList()

        recyclerView = findViewById(R.id.recyclerPacientes)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = PacientesAdapter(pacientesList)
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAddPaciente).setOnClickListener {
            showAddPacienteDialog()
        }
    }

    private fun showAddPacienteDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_paciente, null)
        val etNome = dialogView.findViewById<EditText>(R.id.etNome)
        val etTelefone = dialogView.findViewById<EditText>(R.id.etTelefone)
        val etEmail = dialogView.findViewById<EditText>(R.id.etEmail)
        val etObs = dialogView.findViewById<EditText>(R.id.etObservacoes)

        AlertDialog.Builder(this)
            .setTitle("Adicionar Paciente")
            .setView(dialogView)
            .setPositiveButton("Adicionar") { _, _ ->
                val paciente = Paciente(
                    nome = etNome.text.toString(),
                    telefone = etTelefone.text.toString(),
                    email = etEmail.text.toString(),
                    observacoes = etObs.text.toString()
                )
                db.pacienteDao().insert(paciente)
                pacientesList.add(paciente)
                adapter.notifyItemInserted(pacientesList.size - 1)
                Toast.makeText(this, "Paciente adicionado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}