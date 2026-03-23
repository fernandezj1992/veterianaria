package com.petcare.app.ui.screens.pets

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.entity.PetEntity
import com.petcare.app.data.repository.OwnerRepository
import com.petcare.app.data.repository.PetRepository
import com.petcare.app.model.enums.Sex
import com.petcare.app.model.enums.Species
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PetFormUiState(
    val name: String = "",
    val species: Species = Species.DOG,
    val breed: String = "",
    val dateOfBirth: Long? = null,
    val weight: String = "",
    val sex: Sex = Sex.MALE,
    val notes: String = "",
    val selectedOwnerId: Long? = null,
    val owners: List<OwnerEntity> = emptyList(),
    val isEditing: Boolean = false,
    val isSaved: Boolean = false,
    val errors: Map<String, String> = emptyMap()
)

class PetFormViewModel(
    private val petRepository: PetRepository,
    private val ownerRepository: OwnerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val petId: Long? = savedStateHandle.get<Long>("petId")?.takeIf { it != -1L }

    private val _uiState = MutableStateFlow(PetFormUiState(isEditing = petId != null))
    val uiState: StateFlow<PetFormUiState> = _uiState.asStateFlow()

    init {
        loadOwners()
        if (petId != null) {
            loadPet(petId)
        }
    }

    private fun loadOwners() {
        viewModelScope.launch {
            ownerRepository.getAllFlow().collect { ownerList ->
                _uiState.update { it.copy(owners = ownerList) }
            }
        }
    }

    private fun loadPet(petId: Long) {
        viewModelScope.launch {
            val pet = petRepository.getById(petId) ?: return@launch
            _uiState.update {
                it.copy(
                    name = pet.name,
                    species = pet.species,
                    breed = pet.breed ?: "",
                    dateOfBirth = pet.dateOfBirth,
                    weight = pet.weight?.toString() ?: "",
                    sex = pet.sex,
                    notes = pet.notes ?: "",
                    selectedOwnerId = pet.ownerId,
                    isEditing = true
                )
            }
        }
    }

    fun onNameChanged(value: String) {
        _uiState.update { it.copy(name = value, errors = it.errors - "name") }
    }

    fun onSpeciesChanged(value: Species) {
        _uiState.update { it.copy(species = value) }
    }

    fun onBreedChanged(value: String) {
        _uiState.update { it.copy(breed = value) }
    }

    fun onDateOfBirthChanged(value: Long?) {
        _uiState.update { it.copy(dateOfBirth = value) }
    }

    fun onWeightChanged(value: String) {
        _uiState.update { it.copy(weight = value) }
    }

    fun onSexChanged(value: Sex) {
        _uiState.update { it.copy(sex = value) }
    }

    fun onNotesChanged(value: String) {
        _uiState.update { it.copy(notes = value) }
    }

    fun onOwnerSelected(ownerId: Long) {
        _uiState.update { it.copy(selectedOwnerId = ownerId, errors = it.errors - "owner") }
    }

    fun savePet() {
        val state = _uiState.value
        val errors = mutableMapOf<String, String>()

        if (state.name.isBlank()) {
            errors["name"] = "El nombre es obligatorio"
        }
        if (state.selectedOwnerId == null) {
            errors["owner"] = "Debe seleccionar un propietario"
        }

        if (errors.isNotEmpty()) {
            _uiState.update { it.copy(errors = errors) }
            return
        }

        viewModelScope.launch {
            val weightValue = state.weight.toDoubleOrNull()

            val pet = PetEntity(
                petId = petId ?: 0,
                ownerId = state.selectedOwnerId!!,
                name = state.name.trim(),
                species = state.species,
                breed = state.breed.trim().ifBlank { null },
                dateOfBirth = state.dateOfBirth,
                weight = weightValue,
                sex = state.sex,
                notes = state.notes.trim().ifBlank { null }
            )

            if (petId != null) {
                petRepository.update(pet)
            } else {
                petRepository.insert(pet)
            }

            _uiState.update { it.copy(isSaved = true) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                val savedStateHandle = createSavedStateHandle()
                PetFormViewModel(app.petRepository, app.ownerRepository, savedStateHandle)
            }
        }
    }
}
