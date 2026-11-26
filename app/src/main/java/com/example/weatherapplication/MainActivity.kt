package com.example.weatherapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.ui.screens.DetailScreen
import com.example.weatherapplication.ui.screens.HomeScreen
import com.example.weatherapplication.ui.viewmodel.WeatherVM
import com.example.weatherapplication.ui.theme.WeatherApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherApplicationTheme {
                val weatherViewModel: WeatherVM = viewModel(
                    factory = WeatherVM.Factory
                )
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination =  "HomeScreen")
                {
                    composable(route = "HomeScreen") { HomeScreen(vm = weatherViewModel, onMoreDetails = {navController.navigate("DetailScreen")})}
                    composable(route = "DetailScreen") { DetailScreen(vm = weatherViewModel) }
                }
            }
        }
    }
}

