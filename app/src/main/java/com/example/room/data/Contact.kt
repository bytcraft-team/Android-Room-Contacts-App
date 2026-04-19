package com.example.room.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id : Int? = null ,
    val nom : String ,
    val telephone : String ,
    val email : String

)

