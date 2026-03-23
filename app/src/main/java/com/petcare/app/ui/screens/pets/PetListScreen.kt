package com.petcare.app.ui.screens.pets

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.petcare.app.data.local.relation.PetWithOwner
import com.petcare.app.model.enums.Sex
import com.petcare.app.model.enums.Species
import com.petcare.app.ui.components.ConfirmDialog
import com.petcare.app.ui.components.EmptyStateView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetListScreen(
    onNavigateToDetail: (Long) -> Unit,
    onNavigateToForm: () -> Unit,
    viewModel: PetListViewModel = viewModel(factory = PetListViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var petToDelete by remember { mutableStateOf<PetWithOwner?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mascotas") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToForm) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Agregar mascota"
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SearchBar(
                query = uiState.searchQuery,
                onQueryChange = viewModel::onSearchQueryChanged,
                onSearch = {},
                active = false,
                onActiveChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                placeholder = { Text("Buscar mascota...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Buscar"
                    )
                }
            ) {}

            when {
                uiState.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.pets.isEmpty() -> {
                    if (uiState.searchQuery.isNotBlank()) {
                        EmptyStateView(
                            icon = Icons.Filled.Search,
                            title = "Sin resultados",
                            description = "No se encontraron mascotas para \"${uiState.searchQuery}\""
                        )
                    } else {
                        EmptyStateView(
                            icon = Icons.Filled.Pets,
                            title = "No hay mascotas",
                            description = "Agrega tu primera mascota para comenzar",
                            actionLabel = "Agregar mascota",
                            onAction = onNavigateToForm
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        )
                    ) {
                        items(
                            items = uiState.pets,
                            key = { it.pet.petId }
                        ) { petWithOwner ->
                            SwipeablePetItem(
                                petWithOwner = petWithOwner,
                                onClick = { onNavigateToDetail(petWithOwner.pet.petId) },
                                onDelete = { petToDelete = petWithOwner }
                            )
                        }
                    }
                }
            }
        }
    }

    petToDelete?.let { petData ->
        ConfirmDialog(
            title = "Eliminar mascota",
            message = "¿Estás seguro de que deseas eliminar a ${petData.pet.name}? Esta acción no se puede deshacer.",
            confirmLabel = "Eliminar",
            dismissLabel = "Cancelar",
            isDestructive = true,
            onConfirm = {
                viewModel.deletePet(petData.pet.petId)
                petToDelete = null
            },
            onDismiss = { petToDelete = null }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeablePetItem(
    petWithOwner: PetWithOwner,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
                false
            } else {
                false
            }
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            val color by animateColorAsState(
                targetValue = when (dismissState.targetValue) {
                    SwipeToDismissBoxValue.EndToStart -> MaterialTheme.colorScheme.errorContainer
                    else -> Color.Transparent
                },
                label = "swipe_bg_color"
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color, MaterialTheme.shapes.medium)
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar",
                    tint = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        },
        enableDismissFromStartToEnd = false,
        enableDismissFromEndToStart = true
    ) {
        PetListItem(
            petWithOwner = petWithOwner,
            onClick = onClick
        )
    }
}

@Composable
private fun PetListItem(
    petWithOwner: PetWithOwner,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = speciesColor(petWithOwner.pet.species)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.Pets,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = petWithOwner.pet.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = buildString {
                        append(speciesDisplayName(petWithOwner.pet.species))
                        petWithOwner.pet.breed?.let { append(" - $it") }
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "Dueño: ${petWithOwner.owner.firstName} ${petWithOwner.owner.lastName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun speciesColor(species: Species): Color = when (species) {
    Species.DOG -> Color(0xFF8D6E63)
    Species.CAT -> Color(0xFFFF8A65)
    Species.BIRD -> Color(0xFF4FC3F7)
    Species.RABBIT -> Color(0xFFAED581)
    else -> Color(0xFF90A4AE)
}

internal fun speciesDisplayName(species: Species): String = when (species) {
    Species.DOG -> "Perro"
    Species.CAT -> "Gato"
    Species.BIRD -> "Ave"
    Species.RABBIT -> "Conejo"
    else -> "Otro"
}

internal fun sexDisplayName(sex: Sex): String = when (sex) {
    Sex.MALE -> "Macho"
    else -> "Hembra"
}
