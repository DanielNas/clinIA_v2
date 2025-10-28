package com.example.clinia.ui.pacientes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.model.Paciente

class PacientesAdapter(private val pacientes: List<Paciente>) :
    RecyclerView.Adapter<PacientesAdapter.PacienteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PacienteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_paciente, parent, false)
        return PacienteViewHolder(view)
    }

    override fun onBindViewHolder(holder: PacienteViewHolder, position: Int) {
        val paciente = pacientes[position]
        holder.tvNome.text = paciente.nome
        holder.tvTelefone.text = paciente.telefone
        holder.tvEmail.text = paciente.email
    }

    override fun getItemCount(): Int = pacientes.size

    class PacienteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNome: TextView = itemView.findViewById(R.id.tvNome)
        val tvTelefone: TextView = itemView.findViewById(R.id.tvTelefone)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
    }
}