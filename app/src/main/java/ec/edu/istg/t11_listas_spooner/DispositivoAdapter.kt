package ec.edu.istg.t11_listas_spooner

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DispositivoAdapter(
    private val datos: MutableList<Dispositivo>,
    private val alPulsar: (Dispositivo) -> Unit,
    private val alMantener: (Int) -> Unit
) : RecyclerView.Adapter<DispositivoAdapter.Vista>() {

    inner class Vista(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivIcono: ImageView = itemView.findViewById(R.id.ivIcono)
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tvDescripcion)

        init {
            itemView.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    alPulsar(datos[pos])
                }
            }
            itemView.setOnLongClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    alMantener(pos)
                }
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Vista {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dispositivo_card, parent, false)
        return Vista(vista)
    }

    override fun onBindViewHolder(holder: Vista, position: Int) {
        val item = datos[position]
        holder.ivIcono.setImageResource(item.iconoResId)
        holder.tvNombre.text = item.nombre
        holder.tvDescripcion.text = item.descripcion
    }

    override fun getItemCount(): Int = datos.size

    fun agregarAlInicio(nuevo: Dispositivo) {
        datos.add(0, nuevo)
        notifyItemInserted(0)
    }

    fun quitar(pos: Int) {
        if (pos in datos.indices) {
            datos.removeAt(pos)
            notifyItemRemoved(pos)
        }
    }
}

