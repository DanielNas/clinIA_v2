package com.example.clinia.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.ui.cadastro.CadastroActivity
import com.example.clinia.ui.dashboard.DashboardActivity
import com.example.clinia.ui.recuperarSenha.RecuperarSenhaActivity
import com.example.clinia.R

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.editEmail)
        val senha = findViewById<EditText>(R.id.editSenha)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastro)
        val btnEsqueci = findViewById<Button>(R.id.btnRecuperar)

        btnLogin.setOnClickListener {
            val user = email.text.toString()
            val pass = senha.text.toString()

            if (user == "admin" && pass == "123") {
                startActivity(Intent(this, DashboardActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Login incorreto", Toast.LENGTH_SHORT).show()
            }
        }

        btnCadastrar.setOnClickListener {
            startActivity(Intent(this, CadastroActivity::class.java))
        }

        btnEsqueci.setOnClickListener {
            startActivity(Intent(this, RecuperarSenhaActivity::class.java))
        }
    }
}