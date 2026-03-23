package com.petcare.app.ui.screens.appointments.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.petcare.app.data.local.entity.ServiceEntity
import com.petcare.app.data.local.relation.PetWithOwner
import com.petcare.app.model.enums.Species
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingFlowScreen(
    preselectedPetId: Long?,
    onNavigateBack: () -> Unit,
    onBookingComplete: (Long) -> Unit,
    viewModel: BookingViewModel = viewModel(
        factory = BookingViewModel.factory(preselectedPetId)
    )
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.isSaved, uiState.savedAppointmentId) {
        if (uiState.isSaved && uiState.savedAppointmentId != null) {
            onBookingComplete(uiState.savedAppointmentId!!)
        }
    }

    LaunchedEffect(uiState.error) {
        uiState.error?.let { errorMessage ->
            snackbarHostState.showSnackbar(errorMessage)
            viewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agendar Cita") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Step Indicator
            StepIndicator(
                currentStep = uiState.currentStep,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            HorizontalDivider()

            // Step Content
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (uiState.currentStep) {
                    0 -> PetSelectionStep(
                        pets = uiState.pets,
                        selectedPetId = uiState.selectedPetId,
                        onSelectPet = viewModel::selectPet
                    )
                    1 -> ServiceSelectionStep(
                        services = uiState.services,
                        selectedServiceId = uiState.selectedServiceId,
                        onSelectService = viewModel::selectService
                    )
                    2 -> DateTimeSelectionStep(
                        selectedDate = uiState.selectedDate,
                        selectedHour = uiState.selectedHour,
                        selectedMinute = uiState.selectedMinute,
                        hasConflict = uiState.hasConflict,
                        onSelectDate = viewModel::selectDate,
                        onSelectTime = viewModel::selectTime
                    )
                    3 -> ConfirmationStep(
                        uiState = uiState,
                        onNotesChanged = viewModel::updateNotes
                    )
                }
            }

            HorizontalDivider()

            // Bottom Navigation Buttons
            BottomNavigationRow(
                currentStep = uiState.currentStep,
                canGoNext = when (uiState.currentStep) {
                    0 -> uiState.selectedPetId != null
                    1 -> uiState.selectedServiceId != null
                    2 -> uiState.selectedDate != null && uiState.selectedHour != null
                            && uiState.selectedMinute != null && !uiState.hasConflict
                    3 -> true
                    else -> false
                },
                onPrevious = viewModel::previousStep,
                onNext = {
                    if (uiState.currentStep == 3) {
                        viewModel.confirmBooking()
                    } else {
                        viewModel.nextStep()
                    }
                }
            )
        }
    }
}

@Composable
private fun StepIndicator(
    currentStep: Int,
    modifier: Modifier = Modifier
) {
    val stepLabels = listOf("Mascota", "Servicio", "Fecha", "Confirmar")

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        stepLabels.forEachIndexed { index, label ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                index < currentStep -> MaterialTheme.colorScheme.primary
                                index == currentStep -> MaterialTheme.colorScheme.primary
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (index < currentStep) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (index == currentStep) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (index <= currentStep) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PetSelectionStep(
    pets: List<PetWithOwner>,
    selectedPetId: Long?,
    onSelectPet: (Long) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredPets = if (searchQuery.isBlank()) {
        pets
    } else {
        val lower = searchQuery.lowercase()
        pets.filter { petWithOwner ->
            petWithOwner.pet.name.lowercase().contains(lower) ||
                    petWithOwner.owner.firstName.lowercase().contains(lower) ||
                    petWithOwner.owner.lastName.lowercase().contains(lower)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            placeholder = { Text("Buscar mascota...") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        if (filteredPets.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No se encontraron mascotas",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = filteredPets,
                    key = { it.pet.petId }
                ) { petWithOwner ->
                    PetSelectionItem(
                        petWithOwner = petWithOwner,
                        isSelected = petWithOwner.pet.petId == selectedPetId,
                        onClick = { onSelectPet(petWithOwner.pet.petId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PetSelectionItem(
    petWithOwner: PetWithOwner,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .then(
                if (isSelected) {
                    Modifier.border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp)
                    )
                } else {
                    Modifier
                }
            ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onClick
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = petWithOwner.pet.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = buildString {
                        append(
                            when (petWithOwner.pet.species) {
                                Species.DOG -> "Perro"
                                Species.CAT -> "Gato"
                                Species.BIRD -> "Ave"
                                Species.RABBIT -> "Conejo"
                                Species.OTHER -> "Otro"
                            }
                        )
                        petWithOwner.pet.breed?.let { append(" - $it") }
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Due\u00f1o: ${petWithOwner.owner.firstName} ${petWithOwner.owner.lastName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ServiceSelectionStep(
    services: List<ServiceEntity>,
    selectedServiceId: Long?,
    onSelectService: (Long) -> Unit
) {
    val priceFormat = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

    if (services.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No hay servicios disponibles",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = services,
                key = { it.serviceId }
            ) { service ->
                ServiceSelectionItem(
                    service = service,
                    isSelected = service.serviceId == selectedServiceId,
                    priceFormat = priceFormat,
                    onClick = { onSelectService(service.serviceId) }
                )
            }
        }
    }
}

@Composable
private fun ServiceSelectionItem(
    service: ServiceEntity,
    isSelected: Boolean,
    priceFormat: NumberFormat,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .then(
                if (isSelected) {
                    Modifier.border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp)
                    )
                } else {
                    Modifier
                }
            ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onClick
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = service.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                if (!service.description.isNullOrBlank()) {
                    Text(
                        text = service.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = priceFormat.format(service.price),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${service.durationMinutes} min",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun DateTimeSelectionStep(
    selectedDate: Long?,
    selectedHour: Int?,
    selectedMinute: Int?,
    hasConflict: Boolean,
    onSelectDate: (Long) -> Unit,
    onSelectTime: (Int, Int) -> Unit
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = selectedDate
    )

    LaunchedEffect(datePickerState.selectedDateMillis) {
        datePickerState.selectedDateMillis?.let { millis ->
            onSelectDate(millis)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Date Picker
        DatePicker(
            state = datePickerState,
            modifier = Modifier.fillMaxWidth(),
            title = {
                Text(
                    text = "Seleccionar fecha",
                    modifier = Modifier.padding(start = 24.dp, top = 16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            },
            showModeToggle = false
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

        // Time Slots
        Text(
            text = "Seleccionar hora",
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp),
            style = MaterialTheme.typography.titleMedium
        )

        val timeSlots = buildList {
            for (h in 8..17) {
                add(Pair(h, 0))
                add(Pair(h, 30))
            }
            add(Pair(18, 0))
        }

        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            timeSlots.forEach { (hour, minute) ->
                val isSelected = selectedHour == hour && selectedMinute == minute
                val label = String.format(Locale.US, "%02d:%02d", hour, minute)

                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectTime(hour, minute) },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        // Conflict Warning
        if (hasConflict) {
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF3E0)
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color(0xFFE65100),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Ya existe una cita programada en este horario. Por favor selecciona otro horario.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE65100)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun ConfirmationStep(
    uiState: BookingUiState,
    onNotesChanged: (String) -> Unit
) {
    val selectedPet = uiState.pets.find { it.pet.petId == uiState.selectedPetId }
    val selectedService = uiState.services.find { it.serviceId == uiState.selectedServiceId }

    val dateFormat = SimpleDateFormat("EEEE dd 'de' MMMM yyyy", Locale("es", "MX"))
    val priceFormat = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Resumen de la Cita",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        // Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Pet
                SummaryRow(
                    label = "Mascota",
                    value = selectedPet?.pet?.name ?: "-"
                )

                if (selectedPet != null) {
                    SummaryRow(
                        label = "Due\u00f1o",
                        value = "${selectedPet.owner.firstName} ${selectedPet.owner.lastName}"
                    )
                }

                HorizontalDivider()

                // Service
                SummaryRow(
                    label = "Servicio",
                    value = selectedService?.name ?: "-"
                )

                if (selectedService != null) {
                    SummaryRow(
                        label = "Precio",
                        value = priceFormat.format(selectedService.price)
                    )
                    SummaryRow(
                        label = "Duraci\u00f3n",
                        value = "${selectedService.durationMinutes} minutos"
                    )
                }

                HorizontalDivider()

                // Date & Time
                if (uiState.selectedDate != null) {
                    SummaryRow(
                        label = "Fecha",
                        value = dateFormat.format(Date(uiState.selectedDate))
                            .replaceFirstChar { it.uppercase() }
                    )
                }

                if (uiState.selectedHour != null && uiState.selectedMinute != null) {
                    val timeLabel = String.format(
                        Locale.US,
                        "%02d:%02d",
                        uiState.selectedHour,
                        uiState.selectedMinute
                    )
                    SummaryRow(label = "Hora", value = timeLabel)
                }
            }
        }

        // Notes
        OutlinedTextField(
            value = uiState.notes,
            onValueChange = onNotesChanged,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Notas (opcional)") },
            placeholder = { Text("Agregar notas adicionales...") },
            minLines = 3,
            maxLines = 5,
            shape = RoundedCornerShape(12.dp)
        )
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun BottomNavigationRow(
    currentStep: Int,
    canGoNext: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (currentStep > 0) {
            OutlinedButton(
                onClick = onPrevious,
                modifier = Modifier.weight(1f)
            ) {
                Text("Anterior")
            }
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        Button(
            onClick = onNext,
            modifier = Modifier.weight(1f),
            enabled = canGoNext
        ) {
            Text(
                text = if (currentStep == 3) "Confirmar" else "Siguiente"
            )
        }
    }
}
