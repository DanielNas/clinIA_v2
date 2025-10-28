package com.example.clinia.ui.financeiro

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
import com.example.clinia.model.Lancamento

class FinanceiroActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: LancamentosAdapter
    private lateinit var db: AppDatabase
    private lateinit var lancamentosList: MutableList<Lancamento>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_financeiro)

        db = AppDatabase.getDatabase(this)
        lancamentosList = db.lancamentoDao().getAll().toMutableList()

        recyclerView = findViewById(R.id.recyclerLancamentos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = LancamentosAdapter(lancamentosList)
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAddLancamento).setOnClickListener {
            showAddLancamentoDialog()
        }
    }

    private fun showAddLancamentoDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_lancamento, null)
        val etTipo = dialogView.findViewById<EditText>(R.id.etTipo)
        val etCategoria = dialogView.findViewById<EditText>(R.id.etCategoria)
        val etValor = dialogView.findViewById<EditText>(R.id.etValor)
        val etData = dialogView.findViewById<EditText>(R.id.etData)
        val etDescricao = dialogView.findViewById<EditText>(R.id.etDescricao)

        AlertDialog.Builder(this)
            .setTitle("Adicionar Lançamento")
            .setView(dialogView)
            .setPositiveButton("Adicionar") { _, _ ->
                val lancamento = Lancamento(
                    tipo = etTipo.text.toString(),
                    categoria = etCategoria.text.toString(),
                    valor = etValor.text.toString().toDoubleOrNull() ?: 0.0,
                    data = etData.text.toString(),
                    descricao = etDescricao.text.toString()
                )
                db.lancamentoDao().insert(lancamento)
                lancamentosList.add(lancamento)
                adapter.notifyItemInserted(lancamentosList.size - 1)
                Toast.makeText(this, "Lançamento adicionado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}