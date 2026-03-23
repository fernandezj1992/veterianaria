package com.petcare.app.ui.screens.pets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.petcare.app.model.enums.Sex
import com.petcare.app.model.enums.Species
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetFormScreen(
    petId: Long?,
    onNavigateBack: () -> Unit,
    viewModel: PetFormViewModel = viewModel(factory = PetFormViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (uiState.isEditing) "Editar Mascota" else "Nueva Mascota")
                },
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
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Name field (required)
            OutlinedTextField(
                value = uiState.name,
                onValueChange = viewModel::onNameChanged,
                label = { Text("Nombre *") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.errors.containsKey("name"),
                supportingText = uiState.errors["name"]?.let { error ->
                    { Text(error, color = MaterialTheme.colorScheme.error) }
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Species dropdown
            SpeciesDropdown(
                selectedSpecies = uiState.species,
                onSpeciesSelected = viewModel::onSpeciesChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Breed field
            OutlinedTextField(
                value = uiState.breed,
                onValueChange = viewModel::onBreedChanged,
                label = { Text("Raza") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Sex dropdown
            SexDropdown(
                selectedSex = uiState.sex,
                onSexSelected = viewModel::onSexChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Weight field
            OutlinedTextField(
                value = uiState.weight,
                onValueChange = { value ->
                    // Allow only valid numeric input (digits and one decimal point)
                    if (value.isEmpty() || value.matches(Regex("^\\d*\\.?\\d*$"))) {
                        viewModel.onWeightChanged(value)
                    }
                },
                label = { Text("Peso (kg)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Date of birth (simplified text input for MVP)
            DateOfBirthField(
                dateOfBirth = uiState.dateOfBirth,
                onDateChanged = viewModel::onDateOfBirthChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Owner dropdown (required)
            OwnerDropdown(
                owners = uiState.owners,
                selectedOwnerId = uiState.selectedOwnerId,
                onOwnerSelected = viewModel::onOwnerSelected,
                isError = uiState.errors.containsKey("owner"),
                errorMessage = uiState.errors["owner"]
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Notes field (multiline)
            OutlinedTextField(
                value = uiState.notes,
                onValueChange = viewModel::onNotesChanged,
                label = { Text("Notas") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Save button
            Button(
                onClick = viewModel::savePet,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (uiState.isEditing) "Actualizar Mascota" else "Guardar Mascota")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SpeciesDropdown(
    selectedSpecies: Species,
    onSpeciesSelected: (Species) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = speciesDisplayName(selectedSpecies),
            onValueChange = {},
            readOnly = true,
            label = { Text("Especie") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            Species.entries.forEach { species ->
                DropdownMenuItem(
                    text = { Text(speciesDisplayName(species)) },
                    onClick = {
                        onSpeciesSelected(species)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SexDropdown(
    selectedSex: Sex,
    onSexSelected: (Sex) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = sexDisplayName(selectedSex),
            onValueChange = {},
            readOnly = true,
            label = { Text("Sexo") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            Sex.entries.forEach { sex ->
                DropdownMenuItem(
                    text = { Text(sexDisplayName(sex)) },
                    onClick = {
                        onSexSelected(sex)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OwnerDropdown(
    owners: List<com.petcare.app.data.local.entity.OwnerEntity>,
    selectedOwnerId: Long?,
    onOwnerSelected: (Long) -> Unit,
    isError: Boolean,
    errorMessage: String?
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedOwner = owners.find { it.ownerId == selectedOwnerId }
    val displayText = selectedOwner?.let { "${it.firstName} ${it.lastName}" } ?: ""

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = displayText,
            onValueChange = {},
            readOnly = true,
            label = { Text("Propietario *") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable),
            isError = isError,
            supportingText = errorMessage?.let { error ->
                { Text(error, color = MaterialTheme.colorScheme.error) }
            }
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            if (owners.isEmpty()) {
                DropdownMenuItem(
                    text = { Text("No hay propietarios registrados") },
                    onClick = { expanded = false },
                    enabled = false,
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            } else {
                owners.forEach { owner ->
                    DropdownMenuItem(
                        text = { Text("${owner.firstName} ${owner.lastName}") },
                        onClick = {
                            onOwnerSelected(owner.ownerId)
                            expanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }
    }
}

@Composable
private fun DateOfBirthField(
    dateOfBirth: Long?,
    onDateChanged: (Long?) -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    var textValue by remember(dateOfBirth) {
        mutableStateOf(dateOfBirth?.let { dateFormat.format(Date(it)) } ?: "")
    }

    OutlinedTextField(
        value = textValue,
        onValueChange = { input ->
            textValue = input
            // Try to parse the date in dd/MM/yyyy format
            if (input.isBlank()) {
                onDateChanged(null)
            } else {
                try {
                    dateFormat.isLenient = false
                    val date = dateFormat.parse(input)
                    if (date != null) {
                        onDateChanged(date.time)
                    }
                } catch (_: Exception) {
                    // Keep text but don't update the Long value until valid
                }
            }
        },
        label = { Text("Fecha de nacimiento") },
        placeholder = { Text("dd/mm/aaaa") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}
