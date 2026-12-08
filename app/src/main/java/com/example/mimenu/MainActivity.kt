package com.example.mimenu

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    private lateinit var resultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        resultado = findViewById(R.id.txtResultado)

        findViewById<Button>(R.id.btnCategorias).setOnClickListener { view ->
            mostrarMenuEmergente(view)
        }

        registerForContextMenu(findViewById(R.id.txtPlato))
    }

    // Tipo 1: menú de opciones en la barra superior.
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val mensaje = when (item.itemId) {
            R.id.li_perfil -> "Perfil del restaurante"
            R.id.li_cita -> "Tu reserva está lista para agendar"
            R.id.li_acerca -> "Sabores de Casa · Menús Android"
            R.id.li_alerta -> "No tienes notificaciones nuevas"
            R.id.li_salir -> "Gracias por visitarnos"
            else -> return super.onOptionsItemSelected(item)
        }
        mostrarMensaje(mensaje)
        return true
    }

    // Tipo 2: menú emergente anclado al botón de categorías.
    private fun mostrarMenuEmergente(ancla: View) {
        val popup = PopupMenu(this, ancla)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            val categoria = when (item.itemId) {
                R.id.popup_entradas -> "Entradas: empanadas de viento y cevichocho"
                R.id.popup_platos -> "Platos fuertes: locro y seco de pollo"
                R.id.popup_postres -> "Postres: tres leches y helado de paila"
                else -> return@setOnMenuItemClickListener false
            }
            resultado.text = categoria
            true
        }
        popup.show()
    }

    // Tipo 3: menú contextual que aparece al mantener pulsado el plato.
    override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.context_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val mensaje = when (item.itemId) {
            R.id.context_favorito -> "Locro agregado a favoritos"
            R.id.context_compartir -> "Plato listo para compartir"
            R.id.context_detalle -> "Ingredientes: papa, queso, leche y aguacate"
            else -> return super.onContextItemSelected(item)
        }
        resultado.text = mensaje
        return true
    }

    private fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
