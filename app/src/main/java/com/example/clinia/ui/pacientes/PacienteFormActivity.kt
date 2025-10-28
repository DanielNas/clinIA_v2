package com.example.clinia.ui.pacientes

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.clinia.R
import com.example.clinia.data.AppDatabase
import com.example.clinia.model.Paciente
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PacienteFormActivity : AppCompatActivity() {

    private lateinit var editNome: EditText
    private lateinit var editIdade: EditText
    private lateinit var editTelefone: EditText
    private lateinit var editCPF: EditText
    private lateinit var editEmail: EditText
    private lateinit var editEndereco: EditText
    private lateinit var editCidade: EditText
    private lateinit var editObservacoes: EditText
    private lateinit var btnSalvarPaciente: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_paciente_form)

        // 🔹 Inicializa os campos
        editNome = findViewById(R.id.editNome)
        editIdade = findViewById(R.id.editIdade)
        editTelefone = findViewById(R.id.editTelefone)
        editCPF = findViewById(R.id.editCPF)
        editEmail = findViewById(R.id.editEEmail)
        editEndereco = findViewById(R.id.editEndereco)
        editCidade = findViewById(R.id.editCidade)
        editObservacoes = findViewById(R.id.editObservacoes)
        btnSalvarPaciente = findViewById(R.id.btnSalvarPaciente)

        val db = AppDatabase.getDatabase(this)
        val pacienteDao = db.pacienteDao()

        // 🔹 Ação do botão "Salvar"
        btnSalvarPaciente.setOnClickListener {
            val nome = editNome.text.toString().trim()
            val idade = editIdade.text.toString().toIntOrNull()
            val telefone = editTelefone.text.toString().trim()
            val cpf = editCPF.text.toString().trim()
            val email = editEmail.text.toString().trim()
            val endereco = editEndereco.text.toString().trim()
            val cidade = editCidade.text.toString().trim()
            val observacoes = editObservacoes.text.toString().trim()

            if (nome.isEmpty() || idade == null) {
                Toast.makeText(this, "Preencha o nome e a idade!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val paciente = Paciente(
                nome = nome,
                idade = idade,
                telefone = telefone,
                cpf = cpf,
                email = email,
                endereco = endereco,
                cidade = cidade,
                observacoes = observacoes
            )

            CoroutineScope(Dispatchers.IO).launch {
                pacienteDao.insert(paciente)
                runOnUiThread {
                    Toast.makeText(this@PacienteFormActivity, "Paciente salvo com sucesso!", Toast.LENGTH_SHORT).show()
                    finish() // Fecha e volta para a lista de pacientes
                }
            }
        }
    }
}
