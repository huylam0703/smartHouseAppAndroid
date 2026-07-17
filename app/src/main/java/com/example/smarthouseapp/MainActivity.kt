package com.example.smarthouseapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.local.TokenManager
import com.example.smarthouseapp.ui.LoginScreen
import com.example.smarthouseapp.ui.MainScreen
import com.example.smarthouseapp.ui.RegisterScreen
import com.example.smarthouseapp.ui.theme.SmartHouseAppTheme
import com.example.smarthouseapp.viewmodel.LoginViewModel
import com.example.smarthouseapp.viewmodel.RegisterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tokenManager = TokenManager(this)
        // Khởi tạo ApiClient với TokenManager để tự động gắn Bearer Token
        ApiClient.init(tokenManager)

        setContent {
            SmartHouseAppTheme(darkTheme = false, dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    // Kiểm tra xem đã có token chưa để quyết định màn hình bắt đầu
                    var currentScreen by remember { 
                        mutableStateOf(if (tokenManager.getToken() != null) "MAIN" else "LOGIN") 
                    }

                    when (currentScreen) {
                        "LOGIN" -> {
                            val loginViewModel = remember { LoginViewModel(tokenManager) }
                            LoginScreen(
                                viewModel = loginViewModel,
                                onLoginSuccess = { currentScreen = "MAIN" },
                                onNavigateToRegister = { currentScreen = "REGISTER" }
                            )
                        }
                        "REGISTER" -> {
                            val registerViewModel: RegisterViewModel = viewModel()
                            RegisterScreen(
                                viewModel = registerViewModel,
                                onRegisterSuccess = { currentScreen = "LOGIN" },
                                onBackToLogin = { currentScreen = "LOGIN" }
                            )
                        }
                        "MAIN" -> {
                            MainScreen(
                                tokenManager = tokenManager,
                                onLogout = { currentScreen = "LOGIN" }
                            )
                        }
                    }
                }
            }
        }
    }
}
