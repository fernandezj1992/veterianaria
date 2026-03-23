package com.petcare.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.petcare.app.ui.screens.appointments.AppointmentDetailScreen
import com.petcare.app.ui.screens.appointments.AppointmentListScreen
import com.petcare.app.ui.screens.appointments.booking.BookingFlowScreen
import com.petcare.app.ui.screens.home.HomeScreen
import com.petcare.app.ui.screens.owners.OwnerDetailScreen
import com.petcare.app.ui.screens.owners.OwnerFormScreen
import com.petcare.app.ui.screens.owners.OwnerListScreen
import com.petcare.app.ui.screens.pets.PetDetailScreen
import com.petcare.app.ui.screens.pets.PetFormScreen
import com.petcare.app.ui.screens.pets.PetListScreen
import com.petcare.app.ui.screens.services.ServiceListScreen
import com.petcare.app.ui.components.PetCareBottomBar

@Composable
fun PetCareNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in BottomNavItem.entries.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                PetCareBottomBar(
                    currentRoute = currentRoute,
                    onItemSelected = { item ->
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.Home.route) {
                HomeScreen(
                    onNavigateToBooking = { navController.navigate(Routes.Booking.createRoute()) },
                    onNavigateToPets = { navController.navigate(Routes.PetList.route) },
                    onNavigateToServices = { navController.navigate(Routes.ServiceList.route) },
                    onNavigateToAppointmentDetail = { id ->
                        navController.navigate(Routes.AppointmentDetail.createRoute(id))
                    }
                )
            }

            composable(Routes.PetList.route) {
                PetListScreen(
                    onNavigateToDetail = { id -> navController.navigate(Routes.PetDetail.createRoute(id)) },
                    onNavigateToForm = { navController.navigate(Routes.PetForm.createRoute()) }
                )
            }

            composable(
                route = Routes.PetForm.route,
                arguments = listOf(navArgument("petId") { type = NavType.LongType; defaultValue = -1L })
            ) {
                val petId = it.arguments?.getLong("petId")?.takeIf { id -> id != -1L }
                PetFormScreen(
                    petId = petId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.PetDetail.route,
                arguments = listOf(navArgument("petId") { type = NavType.LongType })
            ) {
                val petId = it.arguments?.getLong("petId") ?: return@composable
                PetDetailScreen(
                    petId = petId,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToEdit = { id -> navController.navigate(Routes.PetForm.createRoute(id)) },
                    onNavigateToBooking = { id -> navController.navigate(Routes.Booking.createRoute(id)) },
                    onNavigateToOwnerDetail = { id -> navController.navigate(Routes.OwnerDetail.createRoute(id)) }
                )
            }

            composable(Routes.OwnerList.route) {
                OwnerListScreen(
                    onNavigateToDetail = { id -> navController.navigate(Routes.OwnerDetail.createRoute(id)) },
                    onNavigateToForm = { navController.navigate(Routes.OwnerForm.createRoute()) }
                )
            }

            composable(
                route = Routes.OwnerForm.route,
                arguments = listOf(navArgument("ownerId") { type = NavType.LongType; defaultValue = -1L })
            ) {
                val ownerId = it.arguments?.getLong("ownerId")?.takeIf { id -> id != -1L }
                OwnerFormScreen(
                    ownerId = ownerId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.OwnerDetail.route,
                arguments = listOf(navArgument("ownerId") { type = NavType.LongType })
            ) {
                val ownerId = it.arguments?.getLong("ownerId") ?: return@composable
                OwnerDetailScreen(
                    ownerId = ownerId,
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToEdit = { id -> navController.navigate(Routes.OwnerForm.createRoute(id)) },
                    onNavigateToPetDetail = { id -> navController.navigate(Routes.PetDetail.createRoute(id)) },
                    onNavigateToPetForm = { navController.navigate(Routes.PetForm.createRoute()) }
                )
            }

            composable(Routes.ServiceList.route) {
                ServiceListScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Routes.AppointmentList.route) {
                AppointmentListScreen(
                    onNavigateToDetail = { id ->
                        navController.navigate(Routes.AppointmentDetail.createRoute(id))
                    },
                    onNavigateToBooking = { navController.navigate(Routes.Booking.createRoute()) }
                )
            }

            composable(
                route = Routes.AppointmentDetail.route,
                arguments = listOf(navArgument("appointmentId") { type = NavType.LongType })
            ) {
                val appointmentId = it.arguments?.getLong("appointmentId") ?: return@composable
                AppointmentDetailScreen(
                    appointmentId = appointmentId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Routes.Booking.route,
                arguments = listOf(navArgument("petId") { type = NavType.LongType; defaultValue = -1L })
            ) {
                val petId = it.arguments?.getLong("petId")?.takeIf { id -> id != -1L }
                BookingFlowScreen(
                    preselectedPetId = petId,
                    onNavigateBack = { navController.popBackStack() },
                    onBookingComplete = { appointmentId ->
                        navController.popBackStack()
                        navController.navigate(Routes.AppointmentDetail.createRoute(appointmentId))
                    }
                )
            }
        }
    }
}
