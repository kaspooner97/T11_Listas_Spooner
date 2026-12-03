package ec.edu.istg.t11_listas_spooner

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class DispositivosActivity : AppCompatActivity() {

    private var esCuadricula = false
    private lateinit var rvDispositivos: RecyclerView
    private lateinit var btnModo: Button
    private lateinit var tvTitulo: TextView
    private lateinit var adaptador: DispositivoAdapter
    private lateinit var dispositivos: MutableList<Dispositivo>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dispositivos)

        esCuadricula = savedInstanceState?.getBoolean("modo_cuadricula", false) ?: false

        tvTitulo = findViewById(R.id.tvTitulo)
        btnModo = findViewById(R.id.btnModo)
        rvDispositivos = findViewById(R.id.rvDispositivos)
        val etNuevo = findViewById<EditText>(R.id.etNuevo)
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)

        // PEGA AQUÍ TUS 8 DISPOSITIVOS DENTRO DE mutableListOf( ... )
        dispositivos = mutableListOf(
            Dispositivo("Smartphone", "Teléfono inteligente portátil", android.R.drawable.ic_menu_call),
            Dispositivo("Tablet", "Dispositivo táctil de pantalla amplia", android.R.drawable.ic_menu_gallery),
            Dispositivo("Wear OS", "Relojes inteligentes y vestibles", android.R.drawable.ic_menu_recent_history),
            Dispositivo("Android TV", "Televisores inteligentes y multimedia", android.R.drawable.ic_menu_slideshow),
            Dispositivo("Android Auto", "Sistemas de infoentretenimiento vehicular", android.R.drawable.ic_menu_directions),
            Dispositivo("Foldables", "Dispositivos móviles plegables", android.R.drawable.ic_menu_crop),
            Dispositivo("ChromeOS", "Computadoras portátiles y convertibles", android.R.drawable.ic_menu_manage),
            Dispositivo("Android Things / IoT", "Dispositivos conectados e Internet de las Cosas", android.R.drawable.ic_menu_share)
        )

        adaptador = DispositivoAdapter(
            datos = dispositivos,
            alPulsar = { seleccionado ->
                val intent = Intent(this, DetalleActivity::class.java).apply {
                    putExtra(DetalleActivity.EXTRA_NOMBRE, seleccionado.nombre)
                    putExtra(DetalleActivity.EXTRA_DESCRIPCION, seleccionado.descripcion)
                    putExtra(DetalleActivity.EXTRA_ICONO, seleccionado.iconoResId)
                }
                startActivity(intent)
            },
            alMantener = { pos ->
                val eliminado = dispositivos[pos]
                adaptador.quitar(pos)
                actualizarTitulo()
                Snackbar.make(rvDispositivos, "Eliminado: ${eliminado.nombre}", Snackbar.LENGTH_LONG)
                    .setAction("Deshacer") {
                        dispositivos.add(pos, eliminado)
                        adaptador.notifyItemInserted(pos)
                        actualizarTitulo()
                    }.show()
            }
        )

        rvDispositivos.adapter = adaptador
        aplicarModo()
        actualizarTitulo()

        btnModo.setOnClickListener {
            esCuadricula = !esCuadricula
            aplicarModo()
        }

        btnAgregar.setOnClickListener {
            val nombre = etNuevo.text.toString().trim()
            if (nombre.isNotEmpty()) {
                val nuevo = Dispositivo(
                    nombre = nombre,
                    descripcion = getString(R.string.descripcion_nueva),
                    iconoResId = android.R.drawable.ic_input_add
                )
                adaptador.agregarAlInicio(nuevo)
                rvDispositivos.scrollToPosition(0)
                etNuevo.text.clear()
                actualizarTitulo()
            }
        }
    }

    private fun aplicarModo() {
        if (esCuadricula) {
            val columnas = resources.getInteger(R.integer.columnas)
            rvDispositivos.layoutManager = GridLayoutManager(this, columnas)
            btnModo.setText(R.string.ver_lista)
        } else {
            rvDispositivos.layoutManager = LinearLayoutManager(this)
            btnModo.setText(R.string.ver_cuadricula)
        }
    }

    private fun actualizarTitulo() {
        tvTitulo.text = "Dispositivos (${adaptador.itemCount})"
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("modo_cuadricula", esCuadricula)
    }
}

