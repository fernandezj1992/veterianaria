package com.petcare.app.ui.screens.services

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.entity.ServiceEntity
import com.petcare.app.data.repository.ServiceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class ServiceListUiState(
    val services: List<ServiceEntity> = emptyList(),
    val isLoading: Boolean = true
)

class ServiceListViewModel(
    serviceRepository: ServiceRepository
) : ViewModel() {

    val uiState: StateFlow<ServiceListUiState> = serviceRepository.getActiveFlow()
        .map { services ->
            ServiceListUiState(
                services = services,
                isLoading = false
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ServiceListUiState()
        )

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                ServiceListViewModel(app.serviceRepository)
            }
        }
    }
}
