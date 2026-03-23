package com.petcare.app.ui.screens.appointments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppointmentListUiState(
    val upcomingAppointments: List<AppointmentWithDetails> = emptyList(),
    val pastAppointments: List<AppointmentWithDetails> = emptyList(),
    val selectedTab: Int = 0,
    val isLoading: Boolean = true
)

class AppointmentListViewModel(
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    private val now = System.currentTimeMillis()
    private val selectedTab = MutableStateFlow(0)

    val uiState: StateFlow<AppointmentListUiState> = combine(
        appointmentRepository.getUpcomingFlow(now),
        appointmentRepository.getPastFlow(now),
        selectedTab
    ) { upcoming, past, tab ->
        AppointmentListUiState(
            upcomingAppointments = upcoming,
            pastAppointments = past,
            selectedTab = tab,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppointmentListUiState()
    )

    fun selectTab(index: Int) {
        selectedTab.value = index
    }

    fun cancelAppointment(appointmentId: Long) {
        viewModelScope.launch {
            appointmentRepository.updateStatus(appointmentId, AppointmentStatus.CANCELLED)
        }
    }

    fun completeAppointment(appointmentId: Long) {
        viewModelScope.launch {
            appointmentRepository.updateStatus(appointmentId, AppointmentStatus.COMPLETED)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                AppointmentListViewModel(app.appointmentRepository)
            }
        }
    }
}
