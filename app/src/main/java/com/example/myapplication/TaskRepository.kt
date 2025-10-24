package com.example.myapplication

import com.google.firebase.Timestamp
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.firestore.ktx.toObjects
import com.google.firebase.firestore.ktx.snapshots
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class TaskRepository {
    private val firestore = Firebase.firestore
    private val tasksCollection = firestore.collection("tasks")

    fun getTasks(): Flow<List<Task>> {
        return tasksCollection.orderBy("activityDate", Query.Direction.ASCENDING)
            .snapshots().map { snapshot ->
                snapshot.toObjects<Task>()
            }
    }

    suspend fun addTask(taskName: String, activityDate: Timestamp) {
        try {
            val task = Task(name = taskName, done = false, activityDate = activityDate)
            tasksCollection.add(task).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun updateTaskStatus(taskId: String, done: Boolean) {
        try {
            tasksCollection.document(taskId).update("done", done).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun deleteTask(taskId: String) {
        try {
            tasksCollection.document(taskId).delete().await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}