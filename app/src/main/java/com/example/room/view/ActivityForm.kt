package com.example.room.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.room.R
import androidx.appcompat.app.AppCompatActivity
import com.example.room.data.Contact
import com.example.room.data.ContactDatabase
import com.example.room.repository.ContactRepository
import com.example.room.viewModels.ContactViewModel

class ActivityForm : AppCompatActivity() {

    lateinit var etNom : EditText
    lateinit var etEmail : EditText
    lateinit var etPhone : EditText
    lateinit var btnAjout : Button
    lateinit var result : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)


        etNom = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        btnAjout = findViewById(R.id.btnSave)
        result = findViewById(R.id.result)

        val dao = ContactDatabase.getDatabase(applicationContext).contactDao()
        val repository = ContactRepository(dao)
        val viewModel = ContactViewModel(repository)


        val id = intent.getIntExtra("contactId", -1)
        val tvNom = intent.getStringExtra("nom")
        val tvEmail = intent.getStringExtra("email")
        val tvPhone = intent.getStringExtra("phone")

        if (id != -1){
            etNom.setText(tvNom)
            etPhone.setText(tvPhone)
            etEmail.setText(tvEmail)
        }


        btnAjout.setOnClickListener {
            val nom = etNom.text.toString()
            val email = etEmail.text.toString()
            val phone = etPhone.text.toString()

            if (id != -1) {
                viewModel.updateContact(
                    Contact(
                        id = id,
                        nom = nom,
                        email = email,
                        telephone = phone
                    )
                )

                viewModel.contacts.observe(this) { contacts ->
                    result.text = contacts.toString()
                    finish()

                }
            } else {
                val contact = Contact(id = null, nom = nom, telephone = phone, email = email)
                viewModel.addContact(contact)




            }
        }

        viewModel.contacts.observe(this) { contacts ->
            result.text = contacts.toString()
            finish()

        }

    }

}
