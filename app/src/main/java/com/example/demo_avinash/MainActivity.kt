package com.example.demo_avinash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.demo_avinash.presentation.UI.BookingCalendarScreen
import com.example.demo_avinash.presentation.UI.DetailsPage
import com.example.demo_avinash.presentation.UI.HomeScreen
import com.example.demo_avinash.presentation.UI.Navigation.BottomNavigationBar
import com.example.demo_avinash.presentation.UI.Navigation.NavHostContainer
import com.example.demo_avinash.ui.theme.Demo_avinashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Demo_avinashTheme {
                    val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val hideBottomBarRoutes = listOf("details" , "bookingCalender")
                    Scaffold(
                        containerColor = Color(0xF7111121),
                        bottomBar = {
                            if (currentRoute !in hideBottomBarRoutes) {
                                BottomNavigationBar(navController)
                            }
                        }, content = { padding ->
                            NavHostContainer(navController = navController, padding = padding)
                        }
                    )

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Demo_avinashTheme {
        Greeting("Android")
    }
}