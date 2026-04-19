package com.example.room.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.room.data.Contact
import com.example.room.repository.ContactRepository
import kotlinx.coroutines.launch

class ContactViewModel(val respository : ContactRepository) : ViewModel() {
    val contacts = MutableLiveData<List<Contact>>()

    fun getAllContacts(){
        viewModelScope.launch {
            contacts.value = respository.getContacts()
        }
    }

    fun addContact(contact : Contact) {
        viewModelScope.launch {
            respository.addContact(contact)
            getAllContacts()
        }

    }

    fun updateContact(contact : Contact){
            viewModelScope.launch {
                respository.updateContact(contact)
                getAllContacts()
            }

        }

    fun deleteContact(contact : Contact ){
            viewModelScope.launch {
                respository.deleteContact(contact)
                getAllContacts()
            }
        }

    fun trierParNom() : LiveData<List<Contact>> {
         return respository.trierParNom().asLiveData()

        }

    fun searcByName(query : String) {
        viewModelScope.launch {
            respository.searchByName(query)
        }
    }

    fun deleteById(id : Int){
        viewModelScope.launch {
            respository.deleteById(id)
        }
    }
}

