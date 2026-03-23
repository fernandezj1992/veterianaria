package com.petcare.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Pets
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME("home", "Inicio", Icons.Filled.Home),
    APPOINTMENTS("appointments", "Citas", Icons.Filled.CalendarMonth),
    PETS("pets", "Mascotas", Icons.Filled.Pets),
    OWNERS("owners", "Dueños", Icons.Filled.People)
}
