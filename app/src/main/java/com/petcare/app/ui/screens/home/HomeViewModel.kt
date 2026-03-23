package com.petcare.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.data.repository.OwnerRepository
import com.petcare.app.data.repository.PetRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import java.util.Calendar

data class HomeUiState(
    val petCount: Int = 0,
    val ownerCount: Int = 0,
    val todayCount: Int = 0,
    val upcomingCount: Int = 0,
    val nextAppointments: List<AppointmentWithDetails> = emptyList(),
    val isLoading: Boolean = true
)

class HomeViewModel(
    petRepository: PetRepository,
    ownerRepository: OwnerRepository,
    appointmentRepository: AppointmentRepository
) : ViewModel() {

    private val todayStart: Long
    private val todayEnd: Long

    init {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        todayStart = calendar.timeInMillis

        calendar.apply {
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }
        todayEnd = calendar.timeInMillis
    }

    private val petCountFlow = petRepository.getCountFlow()
    private val ownerCountFlow = ownerRepository.getCountFlow()
    private val todayAppointmentCountFlow = appointmentRepository.getTodayCountFlow(todayStart, todayEnd)
    private val upcomingCountFlow = appointmentRepository.getUpcomingCountFlow(System.currentTimeMillis())
    private val nextAppointmentsFlow = appointmentRepository.getUpcomingLimitedFlow(System.currentTimeMillis(), 5)

    val uiState: StateFlow<HomeUiState> = combine(
        petCountFlow,
        ownerCountFlow,
        todayAppointmentCountFlow,
        upcomingCountFlow,
        nextAppointmentsFlow
    ) { petCount, ownerCount, todayCount, upcomingCount, nextAppointments ->
        HomeUiState(
            petCount = petCount,
            ownerCount = ownerCount,
            todayCount = todayCount,
            upcomingCount = upcomingCount,
            nextAppointments = nextAppointments,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                HomeViewModel(
                    app.petRepository,
                    app.ownerRepository,
                    app.appointmentRepository
                )
            }
        }
    }
}
