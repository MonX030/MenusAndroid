package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/** Hoja 4: modo de acción contextual (reemplaza la barra de la app). */
class Hoja4AccionActivity : AppCompatActivity() {
    private lateinit var txtResultado: TextView
    private val elementos by lazy { resources.getStringArray(R.array.elementos) }
    private var modoAccion: ActionMode? = null
    private var elementoSeleccionado: String = ""

    // Define qué hace el modo de acción: crearlo, atender clics y destruirlo
    private val callback = object : ActionMode.Callback {
        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(R.menu.menu_hoja4, menu)
            mode.title = elementoSeleccionado
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false

        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
            return when (item.itemId) {
                R.id.h4_compartir, R.id.h4_editar, R.id.h4_eliminar -> {
                    txtResultado.text =
                        getString(R.string.h4_accion_sobre, item.title, elementoSeleccionado)
                    mode.finish() // la barra del modo de acción desaparece
                    true
                }
                else -> false
            }
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            modoAccion = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja4_accion)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        // Esta línea convierte la barra azul en la barra de la app
        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))
        txtResultado = findViewById(R.id.txtResultado)

        // ZONA A: instrucciones sueltas dentro de onCreate
        val lista = findViewById<ListView>(R.id.listaElementos)
        lista.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, elementos)
        // Al dejar presionado un elemento se inicia el modo de acción
        lista.setOnItemLongClickListener { _, _, posicion, _ ->
            modoAccion?.finish()
            elementoSeleccionado = elementos[posicion]
            modoAccion = startSupportActionMode(callback)
            true
        }
    }

    // ZONA B: funciones fuera de onCreate
}
