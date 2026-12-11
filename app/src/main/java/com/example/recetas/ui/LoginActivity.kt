package com.example.recetas.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.recetas.databinding.ActivityLoginBinding

/**
 * Actividad inicial encargada de gestionar la autenticación del usuario.
 * Valida las credenciales introducidas y redirige a [MainActivity] enviando el nombre de usuario.
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // CONSTANTES
    private val MYUSER = "admin"
    private val MYPASS = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnValidar.setOnClickListener {
            iniciarLogin()
        }
    }

    private fun iniciarLogin() {
        val user = binding.editUsuario.text.toString().trim()
        val pass = binding.editPass.text.toString().trim()
        val passRepeat = binding.editPassRepeat.text.toString().trim()

        // No campos vacíos
        if (user.isEmpty() || pass.isEmpty() || passRepeat.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        // Doble contraseña
        if (pass != passRepeat) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            return
        }

        // Comprobar usuario y contraseña mediante isLogin()
        if (isLogin(user, pass)) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("usuario", user)
            intent.putExtra("password", pass)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Usuario y/o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun isLogin(user: String, pass: String): Boolean {
        return user == MYUSER && pass == MYPASS
    }
}