package com.example.uthtodo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uthtodo.ui.theme.PrimaryBlue
import com.example.uthtodo.ui.theme.SoftBlue

@Composable
fun StartScreen(onFinishSplash: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBlue)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text("✓", color = PrimaryBlue, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("UTH Todo", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                "Việc học, việc nhà – gọn gàng mỗi ngày",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Bắt đầu →",
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onFinishSplash() }
                    .padding(12.dp)
            )
            Text("Phiên bản 2.1.0", color = Color.White.copy(alpha = 0.75f), fontSize = 12.sp)
        }
    }
}

@Composable
fun OnboardingScreen(
    step: Int,
    onNext: () -> Unit,
    onSkip: () -> Unit
) {
    val title = when (step) {
        1 -> "Mọi việc, gọn trong một chỗ"
        2 -> "Chia theo Học tập và Cuộc sống"
        else -> "Nhắc đúng lúc"
    }
    val desc = when (step) {
        1 -> "Ghi lại bài tập, việc nhà, lịch hẹn. Không còn quên việc nào."
        2 -> "Mỗi việc có nhóm riêng, nhìn là biết hôm nay cần lo gì."
        else -> "Bật thông báo để UTH Todo nhắc bạn trước hạn chót."
    }
    val btnText = if (step == 3) "Bắt đầu ngay" else "Tiếp tục"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(22.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("UTH Todo", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(
                "Bỏ qua",
                color = Color.Gray,
                fontSize = 13.sp,
                modifier = Modifier.clickable { onSkip() }
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(SoftBlue)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(shape = RoundedCornerShape(12.dp), color = Color.White) {
                    Text(
                        when (step) {
                            1 -> "☑  Ôn tập giải thuật"
                            2 -> "Học tập  •  Làm slide thuyết trình"
                            else -> "🔔  Ôn bài Toán lúc 19:00"
                        },
                        color = Color(0xFF0F172A),
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
                if (step != 3) {
                    Surface(shape = RoundedCornerShape(12.dp), color = Color.White) {
                        Text(
                            if (step == 1) "☐  Nộp báo cáo nhóm" else "Cuộc sống  •  Đi siêu thị cuối tuần",
                            color = Color(0xFF0F172A),
                            fontSize = 13.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(desc, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)

        Spacer(modifier = Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (i in 1..3) {
                Box(
                    modifier = Modifier
                        .height(7.dp)
                        .width(if (i == step) 20.dp else 7.dp)
                        .clip(CircleShape)
                        .background(if (i == step) PrimaryBlue else Color.LightGray)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onNext,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text(btnText, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun LoginScreen(
    onGoogleLogin: () -> Unit,
    onGuestContinue: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(PrimaryBlue),
            contentAlignment = Alignment.Center
        ) {
            Text("✓", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Chào mừng đến với\nUTH Todo", fontSize = 26.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Đăng nhập để lưu công việc và đồng bộ trên mọi thiết bị của bạn.",
            color = Color.Gray,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("🔄  Tự động sao lưu, không lo mất dữ liệu", fontSize = 13.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text("📱  Dùng trên nhiều thiết bị dễ dàng", fontSize = 13.sp)

        Spacer(modifier = Modifier.height(24.dp))
        OutlinedButton(
            onClick = onGoogleLogin,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Tiếp tục với Google", fontWeight = FontWeight.SemiBold)
        }
        Spacer(modifier = Modifier.height(10.dp))
        TextButton(
            onClick = onGuestContinue,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Dùng thử không cần tài khoản",
                color = PrimaryBlue,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}