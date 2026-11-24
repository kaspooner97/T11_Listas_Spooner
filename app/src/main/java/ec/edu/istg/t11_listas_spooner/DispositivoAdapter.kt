package ec.edu.istg.t11_listas_spooner// Adaptador personalizado para mostrar la cuadrícula adaptativa de seis libros

// Adaptador personalizado que implementa el patrón ViewHolder para reciclar filas en ListView
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class DispositivoAdapter(
    private val context: Context,
    private val lista: List<Dispositivo>
) : BaseAdapter() {

    companion object {
        private const val TAG = "DispositivoAdapter"
    }

    override fun getCount(): Int = lista.size
    override fun getItem(position: Int): Dispositivo = lista[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            Log.d(TAG, "Inflando nueva fila para posición $position")
            view = LayoutInflater.from(context).inflate(R.layout.item_dispositivo, parent, false)
            holder = ViewHolder(
                view.findViewById(R.id.ivIcono),
                view.findViewById(R.id.tvNombre),
                view.findViewById(R.id.tvDescripcion)
            )
            view.tag = holder
        } else {
            Log.d(TAG, "Reciclando fila existente para posición $position")
            view = convertView
            holder = view.tag as ViewHolder
        }

        val item = getItem(position)
        holder.icono.setImageResource(item.iconoResId)
        holder.nombre.text = item.nombre
        holder.descripcion.text = item.descripcion

        return view
    }

    private class ViewHolder(
        val icono: ImageView,
        val nombre: TextView,
        val descripcion: TextView
    )
}
