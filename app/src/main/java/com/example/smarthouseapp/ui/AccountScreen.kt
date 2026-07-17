package com.example.smarthouseapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.smarthouseapp.viewmodel.AccountViewModel

@Composable
fun AccountScreen(viewModel: AccountViewModel, onLogout: () -> Unit) {
    LaunchedEffect(Unit) {
        viewModel.fetchMyInfo()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (viewModel.isLoading && viewModel.user == null) {
            CircularProgressIndicator()
        } else {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(100.dp),
                tint = Color(0xFF1976D2)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (!viewModel.user?.fullName.isNullOrBlank()) viewModel.user!!.fullName else viewModel.user?.username ?: "User",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(text = "Username: ${viewModel.user?.username ?: "N/A"}", color = Color.Gray)

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Thông tin chi tiết", fontWeight = FontWeight.Bold)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(text = "Vai trò: ${viewModel.user?.roles?.joinToString { it.name } ?: "USER"}")
                    Text(text = "Quyền thiết bị:")
                    viewModel.user?.permissions?.forEach { perm ->
                        Text(text = " • ${perm.name}", modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.logout()
                    onLogout()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(imageVector = Icons.Default.ExitToApp, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "ĐĂNG XUẤT", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
