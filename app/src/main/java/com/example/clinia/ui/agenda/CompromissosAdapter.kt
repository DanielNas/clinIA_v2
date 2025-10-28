package com.example.clinia.ui.agenda

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.model.Compromisso

class CompromissosAdapter(private val compromissos: List<Compromisso>) :
    RecyclerView.Adapter<CompromissosAdapter.CompromissoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompromissoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_compromisso, parent, false)
        return CompromissoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompromissoViewHolder, position: Int) {
        val c = compromissos[position]
        holder.tvPaciente.text = c.paciente
        holder.tvTipo.text = c.tipoAtendimento
        holder.tvHorario.text = c.horario
    }

    override fun getItemCount(): Int = compromissos.size

    class CompromissoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvPaciente: TextView = itemView.findViewById(R.id.tvPaciente)
        val tvTipo: TextView = itemView.findViewById(R.id.tvTipo)
        val tvHorario: TextView = itemView.findViewById(R.id.tvHorario)
    }
}