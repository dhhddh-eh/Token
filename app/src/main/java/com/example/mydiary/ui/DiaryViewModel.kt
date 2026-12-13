package com.example.mydiary.ui
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydiary.data.AppDatabase
import com.example.mydiary.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class DiaryViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getInstance(app).diaryDao()
    val subjects = dao.getAllSubjects().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allTasks = dao.getAllTasks().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allGrades = dao.getAllGrades().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allLessons = dao.getAllLessons().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addSubject(name: String, teacher: String) = viewModelScope.launch { dao.insertSubject(Subject(name = name, teacher = teacher)) }
    fun deleteSubject(s: Subject) = viewModelScope.launch { dao.deleteSubject(s) }
    fun addTask(subjectId: Long, desc: String) = viewModelScope.launch { dao.insertTask(Task(subjectId = subjectId, description = desc)) }
    fun toggleTask(t: Task) = viewModelScope.launch { dao.updateTask(t.copy(isDone = !t.isDone)) }
    fun deleteTask(t: Task) = viewModelScope.launch { dao.deleteTask(t) }
    fun addGrade(subjectId: Long, value: Int) = viewModelScope.launch { dao.insertGrade(Grade(subjectId = subjectId, value = value, date = System.currentTimeMillis())) }
    fun deleteGrade(g: Grade) = viewModelScope.launch { dao.deleteGrade(g) }
    
    // ИСПРАВЛЕНО: используем именованные аргументы
    fun addLesson(subjectId: Long, day: Int, num: Int, room: String?) = viewModelScope.launch { 
        dao.insertLesson(Lesson(subjectId = subjectId, dayOfWeek = day, lessonNumber = num, room = room)) 
    }
    
    fun deleteLesson(l: Lesson) = viewModelScope.launch { dao.deleteLesson(l) }
    fun average(grades: List<Grade>): Double = if (grades.isEmpty()) 0.0 else grades.sumOf { it.value * it.weight }.toDouble() / grades.sumOf { it.weight }
}
