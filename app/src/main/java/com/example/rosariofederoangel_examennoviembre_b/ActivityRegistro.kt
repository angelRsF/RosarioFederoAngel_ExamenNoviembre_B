package com.example.rosariofederoangel_examennoviembre_b

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityRegistro : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val listaUsuarios= arrayListOf<String>()
        val etNombre = findViewById<EditText>(R.id.editTextText)
        val etContrasenia = findViewById<EditText>(R.id.editTextText2)
        val btnReg= findViewById<Button>(R.id.btnRegistrar)
        val texto=findViewById<TextView>(R.id.textView3)

        btnReg.setOnClickListener {
            if (etNombre.text.isNotEmpty()) {
                if (etContrasenia.text.isNotEmpty()){
                    listaUsuarios.add("$etNombre:$etContrasenia")
                    val intent= Intent(this, MainActivity::class.java)
                    intent.putExtra(Intent.EXTRA_TEXT,etNombre.text.toString())
                    intent.putExtra(Intent.EXTRA_TEXT,etContrasenia.text.toString())
                    startActivity(intent)
                }
            }
        }

    }
}