package ec.edu.istg.t11_listas_spooner

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class DispositivosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dispositivos)

        val dispositivos = listOf(
            Dispositivo("Smartphone", "Teléfono inteligente de bolsillo con pantalla táctil", R.drawable.baseline_smartphone_24),
            Dispositivo("Tablet", "Dispositivo táctil de pantalla mediana y grande", R.drawable.baseline_tablet_android_24),
            Dispositivo("Wear OS", "Relojes inteligentes y dispositivos vestibles", R.drawable.baseline_watch_24),
            Dispositivo("Android TV", "Televisores inteligentes y centros multimedia", R.drawable.baseline_tv_24),
            Dispositivo("Android Auto", "Sistemas de infoentretenimiento integrados en vehículos", R.drawable.baseline_directions_car_24),
            Dispositivo("Foldables", "Dispositivos móviles con pantallas plegables", R.drawable.baseline_devices_fold_24),
            Dispositivo("ChromeOS", "Computadoras portátiles con soporte para apps Android", R.drawable.baseline_laptop_24),
            Dispositivo("Android Things / IoT", "Dispositivos embebidos e Internet de las Cosas", R.drawable.baseline_memory_24)
        )

        val listView = findViewById<ListView>(R.id.lvDispositivos)
        listView.adapter = DispositivoAdapter(this, dispositivos)

        listView.setOnItemClickListener { _, _, position, _ ->
            val seleccionado = dispositivos[position]
            val intent = Intent(this, DetalleActivity::class.java).apply {
                putExtra(DetalleActivity.EXTRA_NOMBRE, seleccionado.nombre)
                putExtra(DetalleActivity.EXTRA_DESCRIPCION, seleccionado.descripcion)
                putExtra(DetalleActivity.EXTRA_ICONO, seleccionado.iconoResId)
            }
            startActivity(intent)
        }
    }
}
