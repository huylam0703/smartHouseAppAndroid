package com.example.smarthouseapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.smarthouseapp.data.local.TokenManager
import com.example.smarthouseapp.viewmodel.AccountViewModel
import com.example.smarthouseapp.viewmodel.DeviceViewModel
import com.example.smarthouseapp.viewmodel.HistoryViewModel

@Composable
fun MainScreen(
    tokenManager: TokenManager,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    // Tạo ViewModel cho từng màn hình
    val deviceViewModel: DeviceViewModel = viewModel()
    val historyViewModel: HistoryViewModel = viewModel()
    val accountViewModel = remember { AccountViewModel(tokenManager) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Devices, contentDescription = null) },
                    label = { Text("Thiết bị") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.History, contentDescription = null) },
                    label = { Text("Lịch sử") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Tài khoản") }
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier.padding(innerPadding),
            color = Color.White
        ) {
            when (selectedTab) {
                0 -> DeviceScreen(viewModel = deviceViewModel)
                1 -> HistoryScreen(viewModel = historyViewModel)
                2 -> AccountScreen(viewModel = accountViewModel, onLogout = onLogout)
            }
        }
    }
}
