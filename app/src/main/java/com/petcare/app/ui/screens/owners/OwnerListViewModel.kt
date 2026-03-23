package com.petcare.app.ui.screens.owners

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.OwnerWithPets
import com.petcare.app.data.repository.OwnerRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class OwnerListUiState(
    val owners: List<OwnerWithPets> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)

@OptIn(ExperimentalCoroutinesApi::class)
class OwnerListViewModel(
    private val ownerRepository: OwnerRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")

    private val ownersFlow = _searchQuery.flatMapLatest { query ->
        if (query.isBlank()) {
            ownerRepository.getAllWithPetsFlow()
        } else {
            ownerRepository.getAllWithPetsFlow().map { owners ->
                owners.filter { ownerWithPets ->
                    val owner = ownerWithPets.owner
                    val lowerQuery = query.lowercase()
                    owner.firstName.lowercase().contains(lowerQuery) ||
                            owner.lastName.lowercase().contains(lowerQuery) ||
                            owner.phone.contains(query)
                }
            }
        }
    }

    val uiState: StateFlow<OwnerListUiState> = combine(
        ownersFlow,
        _searchQuery
    ) { owners, query ->
        OwnerListUiState(
            owners = owners,
            searchQuery = query,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = OwnerListUiState()
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                OwnerListViewModel(app.ownerRepository)
            }
        }
    }
}
