package com.example.room.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    @Insert
    suspend fun insertContact(contact: Contact)

    @Update
    suspend fun updateContact(contact: Contact)

    @Delete
    suspend fun deleteContact(contact: Contact)

    @Query("SELECT * FROM Contacts")
     suspend fun getContacts() : List<Contact>

    @Query("SELECT * FROM Contacts ORDER BY nom ASC")
     fun getContactsTrier() : Flow<List<Contact>>

    @Query("SELECT * FROM Contacts WHERE nom LIKE :query")
    suspend fun searchContact(query : String) : Contact

    @Query("DELETE FROM Contacts WHERE id = :id ")
    suspend fun deleteById(id : Int)



}