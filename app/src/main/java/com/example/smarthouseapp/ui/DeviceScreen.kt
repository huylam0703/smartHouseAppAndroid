package com.example.smarthouseapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.smarthouseapp.data.model.DeviceResponse
import com.example.smarthouseapp.viewmodel.DeviceViewModel

@Composable
fun DeviceScreen(viewModel: DeviceViewModel) {
    LaunchedEffect(Unit) {
        viewModel.fetchDevices()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Danh sách thiết bị",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (viewModel.isLoading && viewModel.devices.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            viewModel.errorMessage?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(viewModel.devices) { device ->
                    DeviceCard(device = device, onControlClick = {
                        val targetStatus = when (device.deviceCode) {
                            "LIGHT" -> if (device.currentStatus == "ON") "OFF" else "ON"
                            "FAN" -> if (device.currentStatus == "ON") "OFF" else "ON"
                            "DOOR" -> if (device.currentStatus == "OPEN") "CLOSED" else "OPEN"
                            else -> device.currentStatus
                        }
                        viewModel.controlDevice(device.deviceCode, targetStatus)
                    })
                }
            }
        }
    }
}

@Composable
fun DeviceCard(device: DeviceResponse, onControlClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${getIcon(device.deviceCode)} ${device.deviceName}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Mã: ${device.deviceCode}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Text(
                    text = "Trạng thái: ${device.currentStatus}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (device.currentStatus == "ON" || device.currentStatus == "OPEN") Color(0xFF4CAF50) else Color.Red,
                    fontWeight = FontWeight.Medium
                )
                if (device.hasPermission == false) {
                    Text(text = "(Không có quyền)", style = MaterialTheme.typography.bodySmall, color = Color.Red)
                }
            }

            Button(
                onClick = onControlClick,
                enabled = device.hasPermission != false,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (device.currentStatus == "ON" || device.currentStatus == "OPEN") Color.LightGray else Color(0xFF1976D2)
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Text(text = getButtonText(device.deviceCode, device.currentStatus), color = Color.White)
            }
        }
    }
}

fun getIcon(code: String): String {
    return when (code) {
        "LIGHT" -> "💡"
        "FAN" -> "🌀"
        "DOOR" -> "🚪"
        else -> "❓"
    }
}

fun getButtonText(code: String, status: String): String {
    return when (code) {
        "LIGHT" -> if (status == "ON") "Tắt đèn" else "Bật đèn"
        "FAN" -> if (status == "ON") "Tắt quạt" else "Bật quạt"
        "DOOR" -> if (status == "OPEN") "Đóng cửa" else "Mở cửa"
        else -> "Điều khiển"
    }
}
