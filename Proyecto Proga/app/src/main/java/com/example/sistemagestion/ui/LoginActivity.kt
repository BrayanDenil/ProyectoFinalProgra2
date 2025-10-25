package com.example.sistemagestion.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.sistemagestion.databinding.ActivityLoginBinding
import com.example.sistemagestion.repository.AppRepository

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel by viewModels<LoginViewModel> {
        LoginViewModelFactory(AppRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val correo = binding.etCorreo.text.toString().trim()
            val contraseña = binding.etContrasena.text.toString().trim()

            // Validar campos vacíos
            if (correo.isEmpty() || contraseña.isEmpty()) {
                Toast.makeText(this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Llamada al ViewModel
            viewModel.login(correo, contraseña).observe(this) { response ->
                // Log para depuración
                Log.d("LoginActivity", "Login response: $response")

                if (response.success) {
                    Toast.makeText(this, "Login exitoso", Toast.LENGTH_SHORT).show()

                    // Validar rol ignorando mayúsculas/minúsculas
                    val intent = if (response.rol.equals("admin", ignoreCase = true)) {
                        Intent(this, AdminActivity::class.java)
                    } else {
                        Intent(this, ClienteActivity::class.java)
                    }

                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, response.mensaje ?: "Error desconocido", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}