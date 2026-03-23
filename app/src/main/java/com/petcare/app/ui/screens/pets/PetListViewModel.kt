package com.petcare.app.ui.screens.pets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.PetWithOwner
import com.petcare.app.data.repository.PetRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PetListUiState(
    val pets: List<PetWithOwner> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)

class PetListViewModel(
    private val petRepository: PetRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<PetListUiState> = combine(
        petRepository.getAllWithOwnerFlow(),
        searchQuery
    ) { allPets, query ->
        val filtered = if (query.isBlank()) {
            allPets
        } else {
            allPets.filter { petWithOwner ->
                val lowerQuery = query.lowercase()
                petWithOwner.pet.name.lowercase().contains(lowerQuery) ||
                        (petWithOwner.pet.breed?.lowercase()?.contains(lowerQuery) == true) ||
                        petWithOwner.owner.firstName.lowercase().contains(lowerQuery) ||
                        petWithOwner.owner.lastName.lowercase().contains(lowerQuery)
            }
        }
        PetListUiState(
            pets = filtered,
            searchQuery = query,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PetListUiState()
    )

    fun onSearchQueryChanged(query: String) {
        searchQuery.value = query
    }

    fun deletePet(petId: Long) {
        viewModelScope.launch {
            petRepository.deleteById(petId)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                PetListViewModel(app.petRepository)
            }
        }
    }
}
