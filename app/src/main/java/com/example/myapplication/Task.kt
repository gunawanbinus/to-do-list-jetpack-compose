package com.example.myapplication

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Task(
    @DocumentId val id: String = "",
    val name: String = "",
    val done: Boolean = false,
    val activityDate: Timestamp? = null
)