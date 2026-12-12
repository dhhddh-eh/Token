package com.example.mydiary.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "grades")
data class Grade(@PrimaryKey(autoGenerate = true) val id: Long = 0, val subjectId: Long, val value: Int, val date: Long, val weight: Int = 1)
