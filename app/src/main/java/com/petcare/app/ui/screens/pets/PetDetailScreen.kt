package com.petcare.app.ui.screens.pets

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.petcare.app.PetCareApp
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.data.local.relation.PetWithOwner
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.data.repository.PetRepository
import com.petcare.app.ui.components.ConfirmDialog
import com.petcare.app.ui.components.EmptyStateView
import com.petcare.app.ui.components.SectionHeader
import com.petcare.app.ui.components.StatusChip
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ─── ViewModel ──────────────────────────────────────────────────────────────────

data class PetDetailUiState(
    val petWithOwner: PetWithOwner? = null,
    val appointments: List<AppointmentWithDetails> = emptyList(),
    val isLoading: Boolean = true,
    val isDeleted: Boolean = false
)

class PetDetailViewModel(
    private val petId: Long,
    private val petRepository: PetRepository,
    private val appointmentRepository: AppointmentRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PetDetailUiState())
    val uiState: StateFlow<PetDetailUiState> = _uiState.asStateFlow()

    init {
        loadPetDetails()
        loadAppointments()
    }

    private fun loadPetDetails() {
        viewModelScope.launch {
            val petWithOwner = petRepository.getWithOwner(petId)
            _uiState.update {
                it.copy(petWithOwner = petWithOwner, isLoading = false)
            }
        }
    }

    private fun loadAppointments() {
        viewModelScope.launch {
            appointmentRepository.getByPetIdFlow(petId).collect { appointments ->
                _uiState.update { it.copy(appointments = appointments) }
            }
        }
    }

    fun deletePet() {
        viewModelScope.launch {
            petRepository.deleteById(petId)
            _uiState.update { it.copy(isDeleted = true) }
        }
    }

    companion object {
        fun factory(petId: Long): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PetCareApp
                PetDetailViewModel(petId, app.petRepository, app.appointmentRepository)
            }
        }
    }
}

// ─── Screen ─────────────────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetDetailScreen(
    petId: Long,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Long) -> Unit,
    onNavigateToBooking: (Long) -> Unit,
    onNavigateToOwnerDetail: (Long) -> Unit,
    viewModel: PetDetailViewModel = viewModel(factory = PetDetailViewModel.factory(petId))
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }

    // Navigate back after deletion
    if (uiState.isDeleted) {
        androidx.compose.runtime.LaunchedEffect(Unit) {
            onNavigateBack()
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.petWithOwner?.pet?.name ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(
                                imageVector = Icons.Filled.MoreVert,
                                contentDescription = "Opciones"
                            )
                        }
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Editar") },
                                onClick = {
                                    showMenu = false
                                    onNavigateToEdit(petId)
                                },
                                leadingIcon = {
                                    Icon(Icons.Filled.Edit, contentDescription = null)
                                }
                            )
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        "Eliminar",
                                        color = MaterialTheme.colorScheme.error
                                    )
                                },
                                onClick = {
                                    showMenu = false
                                    showDeleteDialog = true
                                },
                                leadingIcon = {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.petWithOwner == null -> {
                EmptyStateView(
                    icon = Icons.Filled.Pets,
                    title = "Mascota no encontrada",
                    description = "La mascota que buscas ya no existe",
                    modifier = Modifier.padding(paddingValues)
                )
            }

            else -> {
                val petWithOwner = uiState.petWithOwner!!
                val pet = petWithOwner.pet
                val owner = petWithOwner.owner
                val dateFormat = remember {
                    SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Pet header
                    PetHeaderSection(
                        name = pet.name,
                        species = speciesDisplayName(pet.species),
                        breed = pet.breed
                    )

                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                    // Pet info section
                    SectionHeader(title = "Informaci\u00f3n")

                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        DetailRow(label = "Especie", value = speciesDisplayName(pet.species))
                        pet.breed?.let { DetailRow(label = "Raza", value = it) }
                        DetailRow(label = "Sexo", value = sexDisplayName(pet.sex))
                        pet.weight?.let {
                            DetailRow(label = "Peso", value = String.format("%.1f kg", it))
                        }
                        pet.dateOfBirth?.let {
                            DetailRow(
                                label = "Fecha de nacimiento",
                                value = dateFormat.format(Date(it))
                            )
                        }
                        pet.notes?.let { DetailRow(label = "Notas", value = it) }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                    // Owner section
                    SectionHeader(title = "Propietario")

                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .clickable { onNavigateToOwnerDetail(owner.ownerId) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.size(40.dp),
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Person,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "${owner.firstName} ${owner.lastName}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = owner.phone,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                    // Appointments section
                    SectionHeader(title = "Historial de citas")

                    if (uiState.appointments.isEmpty()) {
                        Text(
                            text = "No hay citas registradas",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    } else {
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val appointmentDateFormat = remember {
                                SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                            }
                            uiState.appointments.forEach { appointmentWithDetails ->
                                AppointmentHistoryItem(
                                    appointmentWithDetails = appointmentWithDetails,
                                    dateFormat = appointmentDateFormat
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Book appointment button
                    Button(
                        onClick = { onNavigateToBooking(petId) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CalendarMonth,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Agendar Cita")
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }

    if (showDeleteDialog) {
        ConfirmDialog(
            title = "Eliminar mascota",
            message = "¿Estás seguro de que deseas eliminar a ${uiState.petWithOwner?.pet?.name}? Se eliminarán también todas sus citas. Esta acción no se puede deshacer.",
            confirmLabel = "Eliminar",
            dismissLabel = "Cancelar",
            isDestructive = true,
            onConfirm = {
                showDeleteDialog = false
                viewModel.deletePet()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@Composable
private fun PetHeaderSection(
    name: String,
    species: String,
    breed: String?
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(80.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.Pets,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = buildString {
                append(species)
                breed?.let { append(" - $it") }
            },
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.4f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(0.6f)
        )
    }
}

@Composable
private fun AppointmentHistoryItem(
    appointmentWithDetails: AppointmentWithDetails,
    dateFormat: SimpleDateFormat
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.EventNote,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = appointmentWithDetails.service.name,
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = dateFormat.format(Date(appointmentWithDetails.appointment.dateTime)),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            StatusChip(status = appointmentWithDetails.appointment.status)
        }
    }
}
