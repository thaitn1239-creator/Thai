package com.example.uthtodo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uthtodo.model.TodoTask
import com.example.uthtodo.ui.theme.OrangeTag
import com.example.uthtodo.ui.theme.PrimaryBlue
import com.example.uthtodo.ui.theme.SoftBlue
import com.example.uthtodo.ui.theme.SoftOrange

@Composable
fun GroupBadge(group: String) {
    val isLife = group == "Cuộc sống"
    Surface(
        color = if (isLife) SoftOrange else SoftBlue,
        shape = RoundedCornerShape(6.dp)
    ) {
        Text(
            text = group,
            color = if (isLife) OrangeTag else PrimaryBlue,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun TaskRowCard(
    task: TodoTask,
    onToggleDone: (Int) -> Unit,
    onClick: (TodoTask) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable { onClick(task) },
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggleDone(task.id) }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GroupBadge(task.group)
                    Text(task.time, fontSize = 11.sp, color = Color.Gray)
                }
            }
            Text("›", color = Color.Gray, fontSize = 18.sp)
        }
    }
}

@Composable
fun HomeScreen(
    tasks: List<TodoTask>,
    onToggleDone: (Int) -> Unit,
    onTaskClick: (TodoTask) -> Unit,
    onSeeAll: () -> Unit,
    onOpenProfile: () -> Unit
) {
    val doneCount = tasks.count { it.isDone }
    val total = tasks.size.coerceAtLeast(1)
    val percent = (doneCount * 100) / total
    val studyLeft = tasks.count { it.group == "Học tập" && !it.isDone }
    val lifeLeft = tasks.count { it.group == "Cuộc sống" && !it.isDone }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(SoftBlue)
                            .clickable { onOpenProfile() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("NT", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    Column {
                        Text("Thứ Ba, 20 tháng 10", fontSize = 12.sp, color = Color.Gray)
                        Text("Chào Nhật Thái!", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text("🔔", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(PrimaryBlue)
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Tiến độ hôm nay", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                    Text("$doneCount/${tasks.size} việc", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Bắt đầu từ việc nhỏ nhất nhé.", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)
                }
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$percent%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("🎓 Học tập", fontWeight = FontWeight.Bold)
                        Text("$studyLeft việc còn lại", fontSize = 12.sp, color = Color.Gray)
                    }
                }
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("🏠 Cuộc sống", fontWeight = FontWeight.Bold)
                        Text("$lifeLeft việc còn lại", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Việc hôm nay", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text("Xem tất cả", color = PrimaryBlue, fontSize = 13.sp, modifier = Modifier.clickable { onSeeAll() })
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        items(tasks, key = { it.id }) { task ->
            TaskRowCard(task = task, onToggleDone = onToggleDone, onClick = onTaskClick)
        }
    }
}

@Composable
fun TaskListScreen(
    tasks: List<TodoTask>,
    onToggleDone: (Int) -> Unit,
    onTaskClick: (TodoTask) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Tất cả") }

    val filtered = tasks.filter {
        val matchFilter = selectedFilter == "Tất cả" || it.group == selectedFilter
        val matchQuery = it.title.contains(query, ignoreCase = true)
        matchFilter && matchQuery
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Danh sách", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("${tasks.count { !it.isDone }} việc chưa xong", color = Color.Gray, fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Tìm công việc...") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Tất cả", "Học tập", "Cuộc sống").forEach { tab ->
                FilterChip(
                    selected = selectedFilter == tab,
                    onClick = { selectedFilter = tab },
                    label = { Text(tab) }
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn {
            items(filtered, key = { it.id }) { task ->
                TaskRowCard(task = task, onToggleDone = onToggleDone, onClick = onTaskClick)
            }
        }
    }
}

@Composable
fun AddTaskScreen(
    onCancel: () -> Unit,
    onSave: (title: String, group: String, time: String, note: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("Học tập") }
    var time by remember { mutableStateOf("19:00") }
    var note by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Hủy", color = PrimaryBlue, modifier = Modifier.clickable { onCancel() })
            Text("Việc mới", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(
                "Lưu",
                color = PrimaryBlue,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    if (title.isNotBlank()) onSave(title.trim(), group, time, note)
                }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Tên công việc") },
            placeholder = { Text("Ví dụ: Ôn chương 4 - Giải thuật") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("Học tập", "Cuộc sống").forEach { g ->
                Button(
                    onClick = { group = g },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (group == g) PrimaryBlue else MaterialTheme.colorScheme.surface,
                        contentColor = if (group == g) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Text(g)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Giờ nhắc") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Ghi chú") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = {
                if (title.isNotBlank()) onSave(title.trim(), group, time, note)
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text("Lưu công việc", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun TaskDetailScreen(
    task: TodoTask,
    onBack: () -> Unit,
    onComplete: (Int) -> Unit,
    onDelete: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Text("< Danh sách", color = PrimaryBlue, modifier = Modifier.clickable { onBack() })
        Spacer(modifier = Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            GroupBadge(task.group)
            GroupBadge("Cuộc sống")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(task.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("📅  Hạn chót: ${task.dueText}, ${task.time}", fontSize = 13.sp)
                Text("🔔  Nhắc nhở: Trước 15 phút", fontSize = 13.sp)
                Text("⚡  Mức ưu tiên: ${task.priority}", fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = task.note.ifBlank { "Không có ghi chú thêm cho công việc này." },
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier.padding(14.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = { onComplete(task.id) },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text("Đánh dấu hoàn thành", fontWeight = FontWeight.SemiBold)
        }
        TextButton(
            onClick = { onDelete(task.id) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Xóa công việc", color = Color(0xFFDC2626))
        }
    }
}

@Composable
fun ProfileScreen(onBackToSettings: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("< Cài đặt", color = PrimaryBlue, modifier = Modifier.clickable { onBackToSettings() })
            Text("Hồ sơ", fontWeight = FontWeight.Bold)
            Text("Sửa", color = PrimaryBlue)
        }
        Spacer(modifier = Modifier.height(18.dp))
        Box(
            modifier = Modifier.size(64.dp).clip(CircleShape).background(SoftBlue),
            contentAlignment = Alignment.Center
        ) {
            Text("MA", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Nhật Thái", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("minhanh@gmail.com", fontSize = 12.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(shape = RoundedCornerShape(20.dp), color = Color(0xFFDCFCE7)) {
            Text(
                "✓ Đã liên kết tài khoản Google",
                color = Color(0xFF15803D),
                fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("128" to "Việc đã xong", "12 ngày" to "Chuỗi liên tiếp", "86%" to "Đúng hạn").forEach { (num, label) ->
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(num, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(label, fontSize = 11.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    isDark: Boolean,
    onToggleDark: (Boolean) -> Unit,
    onOpenProfile: () -> Unit
) {
    var notifyTask by remember { mutableStateOf(true) }
    var soundEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Cài đặt", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(SoftBlue)
                    .clickable { onOpenProfile() },
                contentAlignment = Alignment.Center
            ) {
                Text("MA", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("GIAO DIỆN", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = { onToggleDark(false) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isDark) PrimaryBlue else MaterialTheme.colorScheme.surface,
                    contentColor = if (!isDark) Color.White else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text("Sáng")
            }
            Button(
                onClick = { onToggleDark(true) },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDark) PrimaryBlue else MaterialTheme.colorScheme.surface,
                    contentColor = if (isDark) Color.White else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text("Tối")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("THÔNG BÁO", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Nhắc việc (trước 15 phút)")
            Switch(checked = notifyTask, onCheckedChange = { notifyTask = it })
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Âm thanh thông báo")
            Switch(checked = soundEnabled, onCheckedChange = { soundEnabled = it })
        }
    }
}