package com.example.mydiary.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "tasks")
data class Task(@PrimaryKey(autoGenerate = true) val id: Long = 0, val subjectId: Long, val description: String, val deadline: Long? = null, val isDone: Boolean = false)
