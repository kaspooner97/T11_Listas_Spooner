package ec.edu.istg.t11_listas_spooner

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class LibroAdapter(
    private val context: Context,
    private val libros: List<Libro>
) : BaseAdapter() {

    override fun getCount(): Int = libros.size
    override fun getItem(position: Int): Libro = libros[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_libro, parent, false)
            holder = ViewHolder(
                view.findViewById(R.id.ivPortada),
                view.findViewById(R.id.tvTitulo),
                view.findViewById(R.id.tvAutor)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val libro = getItem(position)
        holder.portada.setImageResource(libro.portadaResId)
        holder.titulo.text = libro.titulo
        holder.autor.text = libro.autor

        return view
    }

    private class ViewHolder(
        val portada: ImageView,
        val titulo: TextView,
        val autor: TextView
    )
}
