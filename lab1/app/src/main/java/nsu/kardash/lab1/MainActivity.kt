package nsu.kardash.lab1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.navigation.compose.currentBackStackEntryAsState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("NAVIGATION", "MainActivity created")

        setContent {
            NavigationApp(onExit = {
                Log.d("NAVIGATION", "Приложение закрывается с экрана A")
                finishAffinity()
            })
        }
    }

}

@Composable
fun NavigationApp(onExit: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Log.d("NAVIGATION", "Текущий экран: $currentRoute")

    NavHost(navController = navController, startDestination = "A") {
        composable("A") { ScreenA(navController, onExit) }
        composable("B") { ScreenB(navController) }
        composable("C") { ScreenC(navController) }
    }
}

@Composable
fun ScreenA(navController: NavHostController, onExit: () -> Unit) {
    Log.d("NAVIGATION", "Показан экран A")

    // Обрабатываем кнопку "Назад" — закрываем приложение
    BackHandler {
        Log.d("NAVIGATION", "Назад на экране A — закрываем приложение")
        onExit()
    }

    ScreenTemplate(
        title = "Экран A",
        color = Color(0xFF03A9F4),
        nextText = "Перейти к экрану B",
        onNext = {
            Log.d("NAVIGATION", "A → B")
            navController.navigate("B")
        },
        extraButton = {
            Button(onClick = {
                Log.d("NAVIGATION", "Кнопка выхода нажата на экране A")
                onExit()
            }) {
                Text("Выйти из приложения")
            }
        }
    )
}

@Composable
fun ScreenB(navController: NavHostController) {
    Log.d("NAVIGATION", "Показан экран B")

    ScreenTemplate(
        title = "Экран B",
        color = Color(0xFF9C27B0),
        nextText = "Перейти к экрану C",
        onNext = {
            Log.d("NAVIGATION", "B → C")
            navController.navigate("C")
        }
    )
}

@Composable
fun ScreenC(navController: NavHostController) {
    Log.d("NAVIGATION", "Показан экран C")

    ScreenTemplate(
        title = "Экран C",
        color = Color(0xFF4CAF50),
        nextText = "Перейти к экрану A",
        onNext = {
            Log.d("NAVIGATION", "C → A")
            // очищаем стек, чтобы при возврате на A кнопка назад закрывала приложение
            navController.navigate("A") {
                popUpTo("A") { inclusive = true }
            }
        }
    )
}

/**
 * Универсальный шаблон для экранов
 */
@Composable
fun ScreenTemplate(
    title: String,
    color: Color,
    nextText: String,
    onNext: () -> Unit,
    extraButton: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = title, style = MaterialTheme.typography.headlineLarge, color = Color.White)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onNext) {
                Text(text = nextText)
            }
            Spacer(modifier = Modifier.height(16.dp))
            // Если есть дополнительная кнопка (например, "Выход" на экране A)
            extraButton?.invoke()
        }
    }
}
