package com.example.clinia.ui.financeiro

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.clinia.R
import com.example.clinia.model.Lancamento

class LancamentosAdapter(private val lancamentos: List<Lancamento>) :
    RecyclerView.Adapter<LancamentosAdapter.LancamentoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LancamentoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lancamento, parent, false)
        return LancamentoViewHolder(view)
    }

    override fun onBindViewHolder(holder: LancamentoViewHolder, position: Int) {
        val l = lancamentos[position]
        holder.tvCategoria.text = "${l.tipo} - ${l.categoria}"
        holder.tvValor.text = "R$ ${l.valor}"
        holder.tvData.text = l.data
    }

    override fun getItemCount(): Int = lancamentos.size

    class LancamentoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategoria: TextView = itemView.findViewById(R.id.tvCategoria)
        val tvValor: TextView = itemView.findViewById(R.id.tvValor)
        val tvData: TextView = itemView.findViewById(R.id.tvData)
    }
}
