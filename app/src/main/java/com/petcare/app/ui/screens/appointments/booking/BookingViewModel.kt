package com.petcare.app.ui.screens.appointments.booking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.entity.AppointmentEntity
import com.petcare.app.data.local.entity.ServiceEntity
import com.petcare.app.data.local.relation.PetWithOwner
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.data.repository.PetRepository
import com.petcare.app.data.repository.ServiceRepository
import com.petcare.app.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class BookingUiState(
    val currentStep: Int = 0,
    val pets: List<PetWithOwner> = emptyList(),
    val services: List<ServiceEntity> = emptyList(),
    val selectedPetId: Long? = null,
    val selectedServiceId: Long? = null,
    val selectedDate: Long? = null,
    val selectedHour: Int? = null,
    val selectedMinute: Int? = null,
    val notes: String = "",
    val hasConflict: Boolean = false,
    val isSaved: Boolean = false,
    val savedAppointmentId: Long? = null,
    val error: String? = null
)

class BookingViewModel(
    private val petRepository: PetRepository,
    private val serviceRepository: ServiceRepository,
    private val appointmentRepository: AppointmentRepository,
    private val preselectedPetId: Long?
) : ViewModel() {

    private val wizardState = MutableStateFlow(BookingUiState())

    val uiState: StateFlow<BookingUiState> = combine(
        petRepository.getAllWithOwnerFlow(),
        serviceRepository.getActiveFlow(),
        wizardState
    ) { pets, services, state ->
        state.copy(
            pets = pets,
            services = services
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BookingUiState()
    )

    init {
        if (preselectedPetId != null && preselectedPetId > 0) {
            wizardState.update { it.copy(selectedPetId = preselectedPetId) }
        }
    }

    fun selectPet(petId: Long) {
        wizardState.update { it.copy(selectedPetId = petId) }
    }

    fun selectService(serviceId: Long) {
        wizardState.update {
            it.copy(
                selectedServiceId = serviceId,
                hasConflict = false
            )
        }
        checkConflictIfReady()
    }

    fun selectDate(millis: Long) {
        wizardState.update {
            it.copy(
                selectedDate = millis,
                hasConflict = false
            )
        }
        checkConflictIfReady()
    }

    fun selectTime(hour: Int, minute: Int) {
        wizardState.update {
            it.copy(
                selectedHour = hour,
                selectedMinute = minute,
                hasConflict = false
            )
        }
        checkConflictIfReady()
    }

    fun updateNotes(notes: String) {
        wizardState.update { it.copy(notes = notes) }
    }

    fun nextStep() {
        val current = wizardState.value.currentStep
        if (current < 3) {
            wizardState.update { it.copy(currentStep = current + 1, error = null) }
        }
    }

    fun previousStep() {
        val current = wizardState.value.currentStep
        if (current > 0) {
            wizardState.update { it.copy(currentStep = current - 1, error = null) }
        }
    }

    fun clearError() {
        wizardState.update { it.copy(error = null) }
    }

    private fun checkConflictIfReady() {
        val state = wizardState.value
        val date = state.selectedDate ?: return
        val hour = state.selectedHour ?: return
        val minute = state.selectedMinute ?: return
        val serviceId = state.selectedServiceId ?: return

        viewModelScope.launch {
            val service = serviceRepository.getById(serviceId) ?: return@launch
            val proposedStart = computeDateTime(date, hour, minute)
            val proposedEnd = proposedStart + (service.durationMinutes * 60_000L)
            val conflict = appointmentRepository.hasConflict(proposedStart, proposedEnd)
            wizardState.update { it.copy(hasConflict = conflict) }
        }
    }

    fun confirmBooking() {
        val state = wizardState.value
        val petId = state.selectedPetId ?: run {
            wizardState.update { it.copy(error = "Selecciona una mascota") }
            return
        }
        val serviceId = state.selectedServiceId ?: run {
            wizardState.update { it.copy(error = "Selecciona un servicio") }
            return
        }
        val date = state.selectedDate ?: run {
            wizardState.update { it.copy(error = "Selecciona una fecha") }
            return
        }
        val hour = state.selectedHour ?: run {
            wizardState.update { it.copy(error = "Selecciona una hora") }
            return
        }
        val minute = state.selectedMinute ?: run {
            wizardState.update { it.copy(error = "Selecciona una hora") }
            return
        }

        viewModelScope.launch {
            try {
                val pet = petRepository.getById(petId) ?: run {
                    wizardState.update { it.copy(error = "Mascota no encontrada") }
                    return@launch
                }
                val service = serviceRepository.getById(serviceId) ?: run {
                    wizardState.update { it.copy(error = "Servicio no encontrado") }
                    return@launch
                }

                val startDateTime = computeDateTime(date, hour, minute)
                val endDateTime = startDateTime + (service.durationMinutes * 60_000L)

                val appointment = AppointmentEntity(
                    petId = petId,
                    ownerId = pet.ownerId,
                    serviceId = serviceId,
                    dateTime = startDateTime,
                    endDateTime = endDateTime,
                    status = AppointmentStatus.SCHEDULED,
                    notes = state.notes.ifBlank { null }
                )

                val insertedId = appointmentRepository.insert(appointment)
                wizardState.update {
                    it.copy(
                        isSaved = true,
                        savedAppointmentId = insertedId,
                        error = null
                    )
                }
            } catch (e: Exception) {
                wizardState.update {
                    it.copy(error = "Error al guardar la cita: ${e.localizedMessage}")
                }
            }
        }
    }

    private fun computeDateTime(dateMillis: Long, hour: Int, minute: Int): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = dateMillis
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    companion object {
        fun factory(preselectedPetId: Long? = null): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                BookingViewModel(
                    petRepository = app.petRepository,
                    serviceRepository = app.serviceRepository,
                    appointmentRepository = app.appointmentRepository,
                    preselectedPetId = preselectedPetId
                )
            }
        }
    }
}
