package com.example.clinia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.ui.login.LoginActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Apenas abre a tela de login
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
