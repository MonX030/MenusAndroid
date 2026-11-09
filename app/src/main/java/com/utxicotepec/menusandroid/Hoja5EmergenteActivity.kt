package com.utxicotepec.menusandroid

import android.os.Bundle
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/** Hoja 5: menú emergente anclado a un botón. */
class Hoja5EmergenteActivity : AppCompatActivity() {
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja5_emergente)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        // Esta línea convierte la barra azul en la barra de la app
        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))
        txtResultado = findViewById(R.id.txtResultado)

        // ZONA A: instrucciones sueltas dentro de onCreate
        findViewById<Button>(R.id.btnMenu).setOnClickListener { boton ->
            // Al pasarle el botón como ancla, el menú se despliega justo debajo de él
            val menuEmergente = PopupMenu(this, boton)
            menuEmergente.menuInflater.inflate(R.menu.menu_hoja5, menuEmergente.menu)
            menuEmergente.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.h5_opcion_uno, R.id.h5_opcion_dos, R.id.h5_opcion_tres -> {
                        txtResultado.text = getString(R.string.elegiste, item.title)
                        true
                    }
                    else -> false
                }
            }
            menuEmergente.show()
        }
    }

    // ZONA B: funciones fuera de onCreate
}
