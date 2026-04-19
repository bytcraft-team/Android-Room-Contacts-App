package com.example.room.repository

import com.example.room.data.Contact
import com.example.room.data.ContactDao
import kotlinx.coroutines.flow.Flow

class ContactRepository (val dao : ContactDao) {

    suspend fun getContacts() = dao.getContacts()

    suspend fun addContact(contact: Contact) {
        dao.insertContact(contact)
    }

    suspend fun updateContact(contact: Contact){
        dao.updateContact(contact)
    }

    suspend fun deleteContact(contact: Contact){
        dao.deleteContact(contact)
    }

     fun trierParNom() : Flow<List<Contact>>{
        return dao.getContactsTrier()
    }

    suspend fun searchByName(query : String) : Contact{
        return dao.searchContact(query)
    }

    suspend fun deleteById(id : Int) {
        dao.deleteById(id)
    }


}