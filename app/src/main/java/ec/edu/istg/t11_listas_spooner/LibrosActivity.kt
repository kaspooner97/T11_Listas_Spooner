package ec.edu.istg.t11_listas_spooner

import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LibrosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_libros)

        val libros = listOf(
            Libro("Clean Code", "Robert C. Martin", R.drawable.libro_1),
            Libro("El Principito", "Antoine de Saint-Exupéry", R.drawable.libro_2),
            Libro("1984", "George Orwell", R.drawable.libro_3),
            Libro("Don Quijote de la Mancha", "Miguel de Cervantes", R.drawable.libro_4),
            Libro("Kotlin in Action", "Dmitry Jemerov", R.drawable.libro_5),
            Libro("Cien años de soledad", "Gabriel García Márquez", R.drawable.libro_6)
        )

        val gridView = findViewById<GridView>(R.id.gvLibros)
        gridView.adapter = LibroAdapter(this, libros)

        gridView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Libro: ${libros[position].titulo}", Toast.LENGTH_SHORT).show()
        }
    }
}
