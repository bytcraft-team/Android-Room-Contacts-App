package com.example.room.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.room.R
import com.example.room.adapter.ContactAdapter
import com.example.room.data.ContactDatabase
import com.example.room.repository.ContactRepository
import com.example.room.viewModels.ContactViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    lateinit var btnAdd : FloatingActionButton
    lateinit var recycler : RecyclerView
    lateinit var search : SearchView
    lateinit var btnSort : Button
    lateinit var  viewModel : ContactViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnAdd = findViewById(R.id.btnAdd)
        recycler = findViewById(R.id.recyclerView)
        search = findViewById(R.id.searchView)
        btnSort = findViewById(R.id.btnSort)

        recycler.layoutManager = LinearLayoutManager(this)

        val dao = ContactDatabase.getDatabase(applicationContext).contactDao()
        val repository = ContactRepository(dao)
         viewModel = ContactViewModel(repository)


        viewModel.getAllContacts()
        viewModel.contacts.observe(this){ contacts ->
            recycler.adapter = ContactAdapter(
                contacts ,
                onEdit = {contact ->
                    val intent = Intent(this , ActivityForm::class.java)
                    intent.putExtra("contactId" , contact.id)
                    intent.putExtra("nom" , contact.nom)
                    intent.putExtra("email" , contact.email)
                    intent.putExtra("phone" , contact.telephone)
                    startActivity(intent)
                },
                onDelete = {contact ->
                    viewModel.deleteContact(contact)

                }
            )

        }

        btnSort.setOnClickListener {
            viewModel.trierParNom().observe(this){contacts ->
                recycler.adapter = ContactAdapter(
                    contacts,
                    onEdit = { contact ->
                        val intent = Intent(this , ActivityForm::class.java)
                        intent.putExtra("contactId" , contact.id)
                        startActivity(intent)
                    },
                    onDelete = {contact ->
                        viewModel.deleteContact(contact)
                    }
                )

            }
        }


        btnAdd.setOnClickListener {
            startActivity(Intent(this , ActivityForm::class.java))
        }

    }

//Mise a jour de l'interface
    override fun onResume() {
        super.onResume()
        viewModel.getAllContacts()
    }
}