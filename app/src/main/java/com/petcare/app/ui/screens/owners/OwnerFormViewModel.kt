package com.petcare.app.ui.screens.owners

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.repository.OwnerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OwnerFormUiState(
    val firstName: String = "",
    val lastName: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val isEditing: Boolean = false,
    val isSaved: Boolean = false,
    val errors: Map<String, String> = emptyMap()
)

class OwnerFormViewModel(
    private val ownerRepository: OwnerRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val ownerId: Long? = savedStateHandle.get<Long>("ownerId")

    private val _uiState = MutableStateFlow(OwnerFormUiState())
    val uiState: StateFlow<OwnerFormUiState> = _uiState.asStateFlow()

    init {
        if (ownerId != null && ownerId > 0L) {
            loadOwner(ownerId)
        }
    }

    private fun loadOwner(id: Long) {
        viewModelScope.launch {
            val owner = ownerRepository.getById(id)
            if (owner != null) {
                _uiState.update {
                    it.copy(
                        firstName = owner.firstName,
                        lastName = owner.lastName,
                        phone = owner.phone,
                        email = owner.email ?: "",
                        address = owner.address ?: "",
                        isEditing = true
                    )
                }
            }
        }
    }

    fun onFirstNameChange(value: String) {
        _uiState.update {
            it.copy(
                firstName = value,
                errors = it.errors - "firstName"
            )
        }
    }

    fun onLastNameChange(value: String) {
        _uiState.update {
            it.copy(
                lastName = value,
                errors = it.errors - "lastName"
            )
        }
    }

    fun onPhoneChange(value: String) {
        _uiState.update {
            it.copy(
                phone = value,
                errors = it.errors - "phone"
            )
        }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun onAddressChange(value: String) {
        _uiState.update { it.copy(address = value) }
    }

    fun saveOwner() {
        val state = _uiState.value
        val errors = mutableMapOf<String, String>()

        if (state.firstName.isBlank()) {
            errors["firstName"] = "El nombre es obligatorio"
        }
        if (state.lastName.isBlank()) {
            errors["lastName"] = "El apellido es obligatorio"
        }
        if (state.phone.isBlank()) {
            errors["phone"] = "El tel\u00e9fono es obligatorio"
        }

        if (errors.isNotEmpty()) {
            _uiState.update { it.copy(errors = errors) }
            return
        }

        viewModelScope.launch {
            try {
                if (state.isEditing && ownerId != null) {
                    val existingOwner = ownerRepository.getById(ownerId)
                    if (existingOwner != null) {
                        ownerRepository.update(
                            existingOwner.copy(
                                firstName = state.firstName.trim(),
                                lastName = state.lastName.trim(),
                                phone = state.phone.trim(),
                                email = state.email.trim().ifBlank { null },
                                address = state.address.trim().ifBlank { null }
                            )
                        )
                    }
                } else {
                    ownerRepository.insert(
                        OwnerEntity(
                            firstName = state.firstName.trim(),
                            lastName = state.lastName.trim(),
                            phone = state.phone.trim(),
                            email = state.email.trim().ifBlank { null },
                            address = state.address.trim().ifBlank { null }
                        )
                    )
                }
                _uiState.update { it.copy(isSaved = true) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(errors = mapOf("general" to "Error al guardar: ${e.message}"))
                }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                val savedStateHandle = this.createSavedStateHandle()
                OwnerFormViewModel(app.ownerRepository, savedStateHandle)
            }
        }
    }
}
