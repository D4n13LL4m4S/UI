package com.example.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ui.model.Usuario

class MainActivity : AppCompatActivity() {
    companion object {
        val usuarios = mutableListOf<Usuario>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editSenha = findViewById<EditText>(R.id.editSenha)
        val tvEsqueceuSenha = findViewById<TextView>(R.id.tvEsqueceuSenha)
        val btnLogar = findViewById<Button>(R.id.btnLogar)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnLogar.setOnClickListener {
            val email = editEmail.text.toString().trim()
            val senha = editSenha.text.toString().trim()
            if (email.isNotEmpty() && senha.isNotEmpty()) {
                val usuarioEncontrado = usuarios.find { it.email == email && it.senha == senha }
                if (usuarioEncontrado != null) {
                    val intent = Intent(this, ListaUsuariosActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Credenciais inválidas", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Preencha os campos", Toast.LENGTH_SHORT).show()
            }
        }

        btnCadastrar.setOnClickListener {
            mostrarDialogoCadastro()
        }

        tvEsqueceuSenha.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Esqueceu a Senha?")
                .setMessage("Fale Com O Administrador")
                .setPositiveButton("OK", null)
                .show()
        }

    }

    private fun mostrarDialogoCadastro() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_cadastro, null)
        val editEmailCadastro = dialogView.findViewById<EditText>(R.id.editEmailCadastro)
        val editSenhaCadastro = dialogView.findViewById<EditText>(R.id.editSenhaCadastro)

        AlertDialog.Builder(this)
            .setTitle("Cadastro")
            .setView(dialogView)
            .setPositiveButton("Cadastrar") { _, _ ->
                val email = editEmailCadastro.text.toString().trim()
                val senha = editSenhaCadastro.text.toString().trim()
                if (email.isNotEmpty() && senha.isNotEmpty()) {
                    if (usuarios.any { it.email == email }) {
                        Toast.makeText(this, "E-mail já cadastrado", Toast.LENGTH_SHORT).show()
                    } else {
                        val usuario = Usuario(email, senha)
                        usuarios.add(usuario)
                        Toast.makeText(this, "Usuário cadastrado", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Preencha os campos", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}