package com.example.clinia.ui.cadastro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.R
import com.example.clinia.ui.login.LoginActivity

class CadastroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val etNome = findViewById<EditText>(R.id.etNome)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etTelefone = findViewById<EditText>(R.id.etTelefone)
        val etSenha = findViewById<EditText>(R.id.etSenha)
        val etConfirmaSenha = findViewById<EditText>(R.id.etConfirmaSenha)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val senha = etSenha.text.toString()
            val confirma = etConfirmaSenha.text.toString()
            if(senha != confirma) {
                Toast.makeText(this, "Senhas não coincidem", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Cadastro realizado!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }
}