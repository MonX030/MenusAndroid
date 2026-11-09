package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/** Hoja 1: menú de opciones (tres puntos y un icono visible en la barra). */
class Hoja1OpcionesActivity : AppCompatActivity() {
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja1_opciones)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        // Esta línea convierte la barra azul en la barra de la app
        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))
        txtResultado = findViewById(R.id.txtResultado)

        // ZONA A: instrucciones sueltas dentro de onCreate
    }

    // ZONA B: funciones fuera de onCreate
    // Infla (carga) el archivo menu_hoja1.xml en la barra
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_hoja1, menu)
        return true
    }

    // Se ejecuta cuando el usuario toca una opción de la barra
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.h1_buscar, R.id.h1_compartir, R.id.h1_ajustes -> {
                txtResultado.text = getString(R.string.elegiste, item.title)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
