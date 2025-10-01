package com.example.dienthoai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dienthoai.ui.theme.DienthoaiTheme
import routes.Routes
import screens.AddContactScreen
import screens.ContactListScreen
import java.util.concurrent.ConcurrentMap

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.UserList.route //link
    ) {
        // Màn hình danh bạ
        composable(route = Routes.UserList.route) {
            ContactListScreen(
                onAddContactClick = {
                    navController.navigate(Routes.AddUser.route)
                },
                context = LocalContext.current
            )
        }

        // Màn hình thêm liên hệ
        composable(route = Routes.AddUser.route) {
            AddContactScreen(
                onBack = {
                    navController.popBackStack() // Quay lại danh bạ
                }
            )
        }
    }
}
