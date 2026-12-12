package com.example.mydiary.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "lessons")
data class Lesson(@PrimaryKey(autoGenerate = true) val id: Long = 0, val subjectId: Long, val dayOfWeek: Int, val lessonNumber: Int, val room: String? = null)
