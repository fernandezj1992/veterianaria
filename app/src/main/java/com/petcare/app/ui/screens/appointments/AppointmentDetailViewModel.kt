package com.petcare.app.ui.screens.appointments

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppointmentDetailUiState(
    val appointment: AppointmentWithDetails? = null,
    val isLoading: Boolean = true,
    val isDeleted: Boolean = false
)

class AppointmentDetailViewModel(
    private val appointmentRepository: AppointmentRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val appointmentId: Long = savedStateHandle.get<Long>("appointmentId") ?: 0L
    private val isDeleted = MutableStateFlow(false)

    val uiState: StateFlow<AppointmentDetailUiState> = combine(
        appointmentRepository.getWithDetailsFlow(appointmentId),
        isDeleted
    ) { appointment, deleted ->
        AppointmentDetailUiState(
            appointment = appointment,
            isLoading = false,
            isDeleted = deleted
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppointmentDetailUiState()
    )

    fun cancelAppointment() {
        viewModelScope.launch {
            appointmentRepository.updateStatus(appointmentId, AppointmentStatus.CANCELLED)
        }
    }

    fun completeAppointment() {
        viewModelScope.launch {
            appointmentRepository.updateStatus(appointmentId, AppointmentStatus.COMPLETED)
        }
    }

    fun deleteAppointment() {
        viewModelScope.launch {
            appointmentRepository.deleteById(appointmentId)
            isDeleted.value = true
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                val savedStateHandle = createSavedStateHandle()
                AppointmentDetailViewModel(
                    app.appointmentRepository,
                    savedStateHandle
                )
            }
        }
    }
}
