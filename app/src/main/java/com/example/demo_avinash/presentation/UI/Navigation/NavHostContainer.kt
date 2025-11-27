package com.example.demo_avinash.presentation.UI.Navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.demo_avinash.presentation.UI.BookingCalendarScreen
import com.example.demo_avinash.presentation.UI.DetailsPage
import com.example.demo_avinash.presentation.UI.HomeScreen

@Composable
fun NavHostContainer(
    navController: NavHostController,
    padding: PaddingValues
) {

    NavHost(
        navController = navController,

        startDestination = "home",
        modifier = Modifier.padding(paddingValues = padding),

        builder = {
            composable("home") {
                HomeScreen(padding , navController)
            }
            composable("flight") {

            }
            composable("heart") {
            }
            composable("calender") {
                BookingCalendarScreen  (padding , navController )
            }

            composable("details") {
                DetailsPage  (padding , navController )
            }

            composable("bookingCalender") {
                BookingCalendarScreen  (padding , navController )
            }
        })
}
