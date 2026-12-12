package com.example.mydiary.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "subjects")
data class Subject(@PrimaryKey(autoGenerate = true) val id: Long = 0, val name: String, val teacher: String, val colorHex: String = "#4CAF50")
