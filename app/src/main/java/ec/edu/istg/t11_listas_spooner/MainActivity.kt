package ec.edu.istg.t11_listas_spooner

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnIrDispositivos).setOnClickListener {
            startActivity(Intent(this, DispositivosActivity::class.java))
        }

        findViewById<Button>(R.id.btnIrLibros).setOnClickListener {
            startActivity(Intent(this, LibrosActivity::class.java))
        }
    }
}
