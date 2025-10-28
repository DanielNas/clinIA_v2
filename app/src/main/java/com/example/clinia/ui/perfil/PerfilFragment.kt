package com.example.clinia.ui.perfil

import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import com.example.clinia.R
import com.example.clinia.ui.configuracoes.ConfiguracoesActivity
import com.example.clinia.ui.login.LoginActivity

class PerfilFragment : Fragment(R.layout.fragment_perfil) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnEditarFoto = view.findViewById<ImageButton>(R.id.btnEditPhoto)
        btnEditarFoto.setOnClickListener {
            // Abrir tela de edição de foto
        }

        val btnAlterarSenha = view.findViewById<Button>(R.id.btnAlterarSenha)
        btnAlterarSenha.setOnClickListener {
            // Alterar senha
        }
        
        // Configurações do APP
        val btnConfig = view.findViewById<Button>(R.id.btnConfiguracoes)
        btnConfig.setOnClickListener {
            val intent = Intent(requireContext(), ConfiguracoesActivity::class.java)
            startActivity(intent)
            
        }

        // Deslogar usuário e voltar para LoginActivity
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
