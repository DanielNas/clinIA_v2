package com.example.clinia.ui.pacientes

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.data.AppDatabase
import com.example.clinia.model.Paciente
import androidx.appcompat.app.AlertDialog

class PacientesAdapter(
    private val context: Context,
    private val pacientes: MutableList<Paciente>
) : RecyclerView.Adapter<PacientesAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNome: TextView = view.findViewById(R.id.tvNome)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val btnStatus: Button = view.findViewById(R.id.btnStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_paciente, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = pacientes.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val paciente = pacientes[position]
        val db = AppDatabase.getDatabase(context)

        holder.tvNome.text = paciente.nome
        holder.tvStatus.text = if (paciente.ativo) "Ativo" else "Inativo"
        holder.tvStatus.setTextColor(
            if (paciente.ativo) context.getColor(R.color.green)
            else context.getColor(R.color.red_500)
        )

        holder.btnStatus.text = if (paciente.ativo) "Inativar" else "Ativar"

        holder.btnStatus.setOnClickListener {
            val novoStatus = !paciente.ativo
            db.pacienteDao().atualizarStatus(paciente.id, novoStatus)
            pacientes[position] = paciente.copy(ativo = novoStatus)
            notifyItemChanged(position)
        }

        // Abrir edição ao clicar no item
        holder.itemView.setOnClickListener {
            val options = arrayOf("Editar Dados", "Prontuário", "Processo de Alta", "Atestados", "Informações Gerais")

            AlertDialog.Builder(context)
                .setTitle("Escolha uma ação para ${paciente.nome}")
                .setItems(options) { _, which ->
                    when (which) {
                        0 -> { // Editar Dados
                            val intent = Intent(context, PacienteFormActivity::class.java)
                            intent.putExtra("PACIENTE_ID", paciente.id)
                            context.startActivity(intent)
                        }
                        1 -> { // Prontuário
                            val intent = Intent(context, ProntuarioActivity::class.java)
                            intent.putExtra("PACIENTE_ID", paciente.id)
                            context.startActivity(intent)
                        }
                        2 -> { // Processo de Alta
                            val intent = Intent(context, AltaActivity::class.java)
                            intent.putExtra("PACIENTE_ID", paciente.id)
                            context.startActivity(intent)
                        }
                        3 -> { // Atestados
                            val intent = Intent(context, AtestadosActivity::class.java)
                            intent.putExtra("PACIENTE_ID", paciente.id)
                            context.startActivity(intent)
                        }
                        4 -> { // Informações Gerais
                            val intent = Intent(context, InfoPacienteActivity::class.java)
                            intent.putExtra("PACIENTE_ID", paciente.id)
                            context.startActivity(intent)
                        }
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}
