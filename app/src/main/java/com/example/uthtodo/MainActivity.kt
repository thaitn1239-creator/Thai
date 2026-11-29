package com.example.uthtodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uthtodo.model.TodoTask
import com.example.uthtodo.ui.screens.*
import com.example.uthtodo.ui.theme.PrimaryBlue
import com.example.uthtodo.ui.theme.UTHTodoTheme

enum class Screen {
    START, OB1, OB2, OB3, HOME, LIST, ADD, DETAIL, LOGIN, PROFILE, SETTINGS
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDark by remember { mutableStateOf(false) }
            var currentScreen by remember { mutableStateOf(Screen.START) }
            var selectedTaskId by remember { mutableStateOf<Int?>(null) }

            val tasks = remember {
                mutableStateListOf(
                    TodoTask(1, "Nộp bài tập Lập trình di động", "Học tập", "09:00", "Hôm nay", "Cao", "Nộp file .zip lên hệ thống của trường.", true),
                    TodoTask(2, "Ôn chương 3 - Cấu trúc dữ liệu", "Học tập", "14:00", "Hôm nay", "Vừa", "", false),
                    TodoTask(3, "Đi chợ mua đồ cho tuần", "Cuộc sống", "17:30", "Hôm nay", "Vừa", "", false),
                    TodoTask(4, "Tập thể dục 30 phút", "Cuộc sống", "06:30", "Hôm nay", "Thấp", "", true)
                )
            }

            val showBottomBar = currentScreen in listOf(Screen.HOME, Screen.LIST, Screen.SETTINGS, Screen.LOGIN)

            UTHTodoTheme(darkTheme = isDark) {
                Scaffold(
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar {
                                NavigationBarItem(
                                    selected = currentScreen == Screen.HOME,
                                    onClick = { currentScreen = Screen.HOME },
                                    icon = { Text("🏠") },
                                    label = { Text("Trang chủ") }
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.LIST,
                                    onClick = { currentScreen = Screen.LIST },
                                    icon = { Text("📋") },
                                    label = { Text("Danh sách") }
                                )
                                NavigationBarItem(
                                    selected = false,
                                    onClick = { currentScreen = Screen.ADD },
                                    icon = {
                                        Surface(
                                            shape = CircleShape,
                                            color = PrimaryBlue,
                                            modifier = Modifier.size(42.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text("+", color = Color.White)
                                            }
                                        }
                                    },
                                    label = { Text("") }
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.LOGIN,
                                    onClick = { currentScreen = Screen.LOGIN },
                                    icon = { Text("👤") },
                                    label = { Text("Tài khoản") }
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.SETTINGS,
                                    onClick = { currentScreen = Screen.SETTINGS },
                                    icon = { Text("⚙️") },
                                    label = { Text("Cài đặt") }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            Screen.START -> StartScreen(onFinishSplash = { currentScreen = Screen.OB1 })
                            Screen.OB1 -> OnboardingScreen(1, onNext = { currentScreen = Screen.OB2 }, onSkip = { currentScreen = Screen.HOME })
                            Screen.OB2 -> OnboardingScreen(2, onNext = { currentScreen = Screen.OB3 }, onSkip = { currentScreen = Screen.HOME })
                            Screen.OB3 -> OnboardingScreen(3, onNext = { currentScreen = Screen.HOME }, onSkip = { currentScreen = Screen.HOME })
                            Screen.HOME -> HomeScreen(
                                tasks = tasks,
                                onToggleDone = { id ->
                                    val idx = tasks.indexOfFirst { it.id == id }
                                    if (idx != -1) tasks[idx] = tasks[idx].copy(isDone = !tasks[idx].isDone)
                                },
                                onTaskClick = {
                                    selectedTaskId = it.id
                                    currentScreen = Screen.DETAIL
                                },
                                onSeeAll = { currentScreen = Screen.LIST },
                                onOpenProfile = { currentScreen = Screen.PROFILE }
                            )
                            Screen.LIST -> TaskListScreen(
                                tasks = tasks,
                                onToggleDone = { id ->
                                    val idx = tasks.indexOfFirst { it.id == id }
                                    if (idx != -1) tasks[idx] = tasks[idx].copy(isDone = !tasks[idx].isDone)
                                },
                                onTaskClick = {
                                    selectedTaskId = it.id
                                    currentScreen = Screen.DETAIL
                                }
                            )
                            Screen.ADD -> AddTaskScreen(
                                onCancel = { currentScreen = Screen.HOME },
                                onSave = { title, group, time, note ->
                                    val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                                    tasks.add(0, TodoTask(nextId, title, group, time, note = note))
                                    currentScreen = Screen.LIST
                                }
                            )
                            Screen.DETAIL -> {
                                val task = tasks.find { it.id == selectedTaskId }
                                if (task != null) {
                                    TaskDetailScreen(
                                        task = task,
                                        onBack = { currentScreen = Screen.LIST },
                                        onComplete = { id ->
                                            val idx = tasks.indexOfFirst { it.id == id }
                                            if (idx != -1) tasks[idx] = tasks[idx].copy(isDone = true)
                                            currentScreen = Screen.LIST
                                        },
                                        onDelete = { id ->
                                            tasks.removeAll { it.id == id }
                                            currentScreen = Screen.LIST
                                        }
                                    )
                                } else {
                                    currentScreen = Screen.LIST
                                }
                            }
                            Screen.LOGIN -> LoginScreen(
                                onGoogleLogin = { currentScreen = Screen.PROFILE },
                                onGuestContinue = { currentScreen = Screen.HOME }
                            )
                            Screen.PROFILE -> ProfileScreen(onBackToSettings = { currentScreen = Screen.SETTINGS })
                            Screen.SETTINGS -> SettingsScreen(
                                isDark = isDark,
                                onToggleDark = { isDark = it },
                                onOpenProfile = { currentScreen = Screen.PROFILE }
                            )
                        }
                    }
                }
            }
        }
    }
}