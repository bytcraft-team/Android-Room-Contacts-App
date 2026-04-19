package com.example.room.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.room.R
import com.example.room.data.Contact

class ContactAdapter(
    private val contacts: List<Contact>,
    val onEdit : (Contact) -> Unit,
    val onDelete : (Contact) -> Unit
    ): RecyclerView.Adapter<ContactAdapter.ContactViewHolder>()  {

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val tvView = itemView.findViewById<TextView>(R.id.tvView)
        val tvName = itemView.findViewById<TextView>(R.id.tvName)
        val tvEmail = itemView.findViewById<TextView>(R.id.tvPhone)

        val btnEdit = itemView.findViewById<ImageButton>(R.id.btnEdit)
        val btnDelete = itemView.findViewById<ImageButton>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_contact , parent , false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder:  ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.tvName.text = contact.nom
        holder.tvEmail.text = contact.email
        holder.tvView.text = "${contact.nom.first().uppercaseChar()}"

        holder.btnEdit.setOnClickListener {
            onEdit(contact)
        }

        holder.btnDelete.setOnClickListener {
            onDelete(contact)
        }
    }

    override fun getItemCount(): Int {
        return contacts.size
    }
}