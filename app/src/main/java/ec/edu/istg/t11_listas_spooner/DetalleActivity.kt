package ec.edu.istg.t11_listas_spooner// Pantalla de detalle que recibe datos del dispositivo seleccionado mediante Intent


import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_DESCRIPCION = "extra_descripcion"
        const val EXTRA_ICONO = "extra_icono"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: ""
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION) ?: ""
        val iconoResId = intent.getIntExtra(EXTRA_ICONO, 0)

        findViewById<TextView>(R.id.tvDetalleNombre).text = nombre
        findViewById<TextView>(R.id.tvDetalleDescripcion).text = descripcion
        if (iconoResId != 0) {
            findViewById<ImageView>(R.id.ivDetalleIcono).setImageResource(iconoResId)
        }

        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
