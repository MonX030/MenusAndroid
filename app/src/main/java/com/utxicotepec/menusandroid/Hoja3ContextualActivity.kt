package com.utxicotepec.menusandroid

import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/** Hoja 3: menú contextual flotante (al dejar presionado un elemento). */
class Hoja3ContextualActivity : AppCompatActivity() {
    private lateinit var txtResultado: TextView
    private val elementos by lazy { resources.getStringArray(R.array.elementos) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hoja3_contextual)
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
        // El menú contextual flotante aparece al dejar presionado un elemento de la lista
        registerForContextMenu(lista)
    }

    // ZONA B: funciones fuera de onCreate
    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.menu_hoja3, menu)
        if (menuInfo is AdapterView.AdapterContextMenuInfo) {
            menu.setHeaderTitle(elementos[menuInfo.position])
        }
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val info = item.menuInfo as? AdapterView.AdapterContextMenuInfo
        val nombre = info?.let { elementos[it.position] }.orEmpty()
        return when (item.itemId) {
            R.id.h3_editar, R.id.h3_copiar, R.id.h3_eliminar -> {
                txtResultado.text = getString(R.string.h3_accion_sobre, item.title, nombre)
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}
