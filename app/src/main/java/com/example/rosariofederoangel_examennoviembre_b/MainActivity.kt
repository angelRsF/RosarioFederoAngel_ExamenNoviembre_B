package com.example.rosariofederoangel_examennoviembre_b

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        // Obtiene la Toolbar definida en el XML por su ID.

        setSupportActionBar(toolbar)
        textView=findViewById(R.id.textoBienvenida)

        val nomUsuario= "admin"
        val contrasenia="admin"


        val nombreRecibido = intent.getStringExtra(Intent.EXTRA_TEXT)
        val contraseniaRecibido = intent.getStringExtra(Intent.EXTRA_TEXT)

        if (nombreRecibido?.isNotEmpty()==true) {
            if (contraseniaRecibido?.isNotEmpty()==true){
                if (nombreRecibido == nomUsuario) {
                    if (contraseniaRecibido == contrasenia) {
                        textView.text="Bienvenido a la app"
                        //if (savedInstanceState == null) {

                            // Transacción de fragmentos usando la extensión "commit" de fragment-ktx.
//                            supportFragmentManager.commit {
//
//                                // Se coloca FragmentA en el contenedor containerFragmentoA.
//                                // replace() elimina cualquier fragmento previo en ese contenedor.
//                                replace(R.id.containerFragmentoA, FragmentA())
//                            }
                       // }
                    }
                }
            }
        }else{
            val intent=Intent(this, ActivityRegistro::class.java)
            startActivity(intent)
        }

    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Método que se ejecuta cuando el usuario selecciona un item del menú de la toolbar.

        return when(item.itemId) {   // Comprobamos qué opción del menú se pulsó.

            R.id.registro -> {
                val intent=Intent(this, ActivityRegistro::class.java)
                startActivity(intent)
                true   // Indica que la opción del menú fue manejada.
            }

            else -> super.onOptionsItemSelected(item)
            // Si no es ninguna de las opciones específicas, delega al comportamiento por defecto.
        }
    }
}