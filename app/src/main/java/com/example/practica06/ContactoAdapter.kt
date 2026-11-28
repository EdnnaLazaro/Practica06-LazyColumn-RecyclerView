package com.example.practica06

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

// Adapta los contactos para mostrarlos en RecyclerView.
class ContactoAdapter(
    private val onContactoClick: (Contacto) -> Unit
) : ListAdapter<Contacto, ContactoAdapter.ContactoViewHolder>(ContactoDiffCallback()) {

    // Conserva las referencias a las vistas de cada tarjeta.
    class ContactoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tarjeta = itemView as MaterialCardView
        private val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        private val tvTelefono: TextView = itemView.findViewById(R.id.tvTelefono)

        // Asigna los datos y configura la selección del contacto.
        fun bind(contacto: Contacto, onClick: (Contacto) -> Unit) {
            tvNombre.text = contacto.nombre
            tvTelefono.text = "Tel: ${contacto.telefono}"
            tarjeta.setOnClickListener { onClick(contacto) }
        }
    }

    // Crea una tarjeta a partir del diseño XML.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(view)
    }

    // Vincula el contacto correspondiente a la posición.
    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        holder.bind(getItem(position), onContactoClick)
    }
}

// Detecta cambios en la lista para actualizarla eficientemente.
class ContactoDiffCallback : DiffUtil.ItemCallback<Contacto>() {
    // Compara los identificadores de los contactos.
    override fun areItemsTheSame(oldItem: Contacto, newItem: Contacto): Boolean {
        return oldItem.id == newItem.id
    }

    // Comprueba si los datos del contacto cambiaron.
    override fun areContentsTheSame(oldItem: Contacto, newItem: Contacto): Boolean {
        return oldItem == newItem
    }
}
