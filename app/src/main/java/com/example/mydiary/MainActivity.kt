package com.example.mydiary
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.mydiary.ui.DiaryViewModel
import com.example.mydiary.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                val vm: DiaryViewModel = viewModel()
                val items = listOf("subjects" to Icons.Default.List, "tasks" to Icons.Default.CheckCircle, "schedule" to Icons.Default.DateRange, "grades" to Icons.Default.Star, "progress" to Icons.Default.Info)
                Scaffold(
                    bottomBar = { NavigationBar {
                        val entry by nav.currentBackStackEntryAsState()
                        items.forEachIndexed { i, (route, icon) ->
                            NavigationBarItem(selected = entry?.destination?.route == route, onClick = { nav.navigate(route) { popUpTo(nav.graph.startDestinationId) { saveState = true }; launchSingleTop = true; restoreState = true } }, icon = { Icon(icon, null) })
                        }
                    } }
                ) { p ->
                    NavHost(nav, startDestination = "subjects", Modifier.padding(p)) {
                        composable("subjects") { SubjectsScreen(vm) }
                        composable("tasks") { TasksScreen(vm) }
                        composable("schedule") { ScheduleScreen(vm) }
                        composable("grades") { GradesScreen(vm) }
                        composable("progress") { ProgressScreen(vm) }
                    }
                }
            }
        }
    }
}
