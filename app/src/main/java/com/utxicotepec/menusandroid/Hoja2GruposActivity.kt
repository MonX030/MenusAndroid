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

/** Hoja 2: grupo de selección única y opción activable. */
class Hoja2GruposActivity : AppCompatActivity() {
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja2_grupos)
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
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_hoja2, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            // Grupo de selección única: marcar la elegida desmarca las demás
            R.id.h2_orden_nombre, R.id.h2_orden_fecha, R.id.h2_orden_tamano -> {
                item.isChecked = true
                txtResultado.text = getString(R.string.h2_orden_elegido, item.title)
                true
            }
            // Opción activable independiente: se alterna cada vez que se toca
            R.id.h2_mostrar_fotos -> {
                item.isChecked = !item.isChecked
                txtResultado.text = getString(
                    if (item.isChecked) R.string.h2_fotos_activadas
                    else R.string.h2_fotos_desactivadas
                )
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
