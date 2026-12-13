package com.example.mydiary.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mydiary.model.*
import com.example.mydiary.ui.DiaryViewModel

@Composable
fun SubjectsScreen(vm: DiaryViewModel) {
    val subjects by vm.subjects.collectAsStateWithLifecycle()
    var show by remember { mutableStateOf(false) }
    Scaffold(floatingActionButton = { FloatingActionButton(onClick = { show = true }) { Icon(Icons.Default.Add, null) } }) { p ->
        LazyColumn(contentPadding = p) {
            items(subjects) { s ->
                Card(Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(s.name, style = MaterialTheme.typography.titleMedium); Text(s.teacher) }
                        IconButton(onClick = { vm.deleteSubject(s) }) { Icon(Icons.Default.Delete, null) }
                    }
                }
            }
        }
    }
    if (show) {
        var n by remember { mutableStateOf("") }; var t by remember { mutableStateOf("") }
        AlertDialog(onDismissRequest = { show = false }, title = { Text("Предмет") },
            text = { Column { OutlinedTextField(n, { n = it }, label = { Text("Название") }); OutlinedTextField(t, { t = it }, label = { Text("Учитель") }) } },
            confirmButton = { TextButton({ if (n.isNotBlank()) { vm.addSubject(n, t); show = false } }) { Text("ОК") } })
    }
}

@Composable
fun TasksScreen(vm: DiaryViewModel) {
    val tasks by vm.allTasks.collectAsStateWithLifecycle()
    val subjects by vm.subjects.collectAsStateWithLifecycle()
    Scaffold(floatingActionButton = { FloatingActionButton(onClick = { }) { Icon(Icons.Default.Add, null) } }) { p ->
        LazyColumn(contentPadding = p) {
            items(tasks) { task ->
                val sName = subjects.find { it.id == task.subjectId }?.name ?: "?"
                Card(Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(task.isDone, { vm.toggleTask(task) })
                        Column(Modifier.weight(1f)) { Text(task.description); Text(sName, style = MaterialTheme.typography.bodySmall) }
                        IconButton({ vm.deleteTask(task) }) { Icon(Icons.Default.Delete, null) }
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleScreen(vm: DiaryViewModel) {
    val lessons by vm.allLessons.collectAsStateWithLifecycle()
    val subjects by vm.subjects.collectAsStateWithLifecycle()
    val dayNames = listOf("Пн","Вт","Ср","Чт","Пт","Сб","Вс")
    
    LazyColumn(contentPadding = PaddingValues(8.dp)) {
        // ИСПРАВЛЕНО: используем обычный цикл for
        for (day in 1..7) {
            val dLessons = lessons.filter { it.dayOfWeek == day }.sortedBy { it.lessonNumber }
            if (dLessons.isNotEmpty()) {
                item(key = "day_$day") { 
                    Text(dayNames[day-1], Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge) 
                }
                items(dLessons, key = { it.id }) { l ->
                    Card(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 2.dp)) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("${l.lessonNumber}.", Modifier.padding(end = 8.dp))
                            Text(subjects.find { it.id == l.subjectId }?.name ?: "?", Modifier.weight(1f))
                            IconButton({ vm.deleteLesson(l) }) { Icon(Icons.Default.Delete, null) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GradesScreen(vm: DiaryViewModel) {
    val subjects by vm.subjects.collectAsStateWithLifecycle()
    val allGrades by vm.allGrades.collectAsStateWithLifecycle()
    LazyColumn(contentPadding = PaddingValues(8.dp)) {
        items(subjects) { s ->
            val g = allGrades.filter { it.subjectId == s.id }
            Card(Modifier.fillMaxWidth().padding(4.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(s.name, style = MaterialTheme.typography.titleMedium); Text("Ср. балл: ${"%.2f".format(vm.average(g))}")
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        g.forEach { grade -> AssistChip(onClick = { vm.deleteGrade(grade) }, label = { Text(grade.value.toString()) }) }
                    }
                }
            }
        }
    }
}

@Composable
fun ProgressScreen(vm: DiaryViewModel) {
    val subjects by vm.subjects.collectAsStateWithLifecycle()
    val allGrades by vm.allGrades.collectAsStateWithLifecycle()
    val allTasks by vm.allTasks.collectAsStateWithLifecycle()
    LazyColumn(contentPadding = PaddingValues(8.dp)) {
        items(subjects) { s ->
            val g = allGrades.filter { it.subjectId == s.id }
            val t = allTasks.filter { it.subjectId == s.id }
            Card(Modifier.fillMaxWidth().padding(4.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(s.name, style = MaterialTheme.typography.titleMedium)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Оценок: ${g.size}"); Text("Заданий: ${t.count { it.isDone }} из ${t.size}")
                    }
                    LinearProgressIndicator(progress = { if (t.isEmpty()) 0f else t.count { it.isDone }.toFloat() / t.size }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
                }
            }
        }
    }
}
