package com.petcare.app.ui.screens.appointments

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.petcare.app.model.enums.AppointmentStatus
import com.petcare.app.ui.components.ConfirmDialog
import com.petcare.app.ui.components.StatusChip
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppointmentDetailScreen(
    appointmentId: Long,
    onNavigateBack: () -> Unit,
    viewModel: AppointmentDetailViewModel = viewModel(factory = AppointmentDetailViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    var showCancelDialog by remember { mutableStateOf(false) }
    var showCompleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.isDeleted) {
        if (uiState.isDeleted) {
            onNavigateBack()
        }
    }

    if (showCancelDialog) {
        ConfirmDialog(
            title = "Cancelar Cita",
            message = "\u00bfEst\u00e1s seguro de que deseas cancelar esta cita? Esta acci\u00f3n no se puede deshacer.",
            confirmLabel = "Cancelar Cita",
            dismissLabel = "Volver",
            isDestructive = true,
            onConfirm = {
                viewModel.cancelAppointment()
                showCancelDialog = false
            },
            onDismiss = { showCancelDialog = false }
        )
    }

    if (showCompleteDialog) {
        ConfirmDialog(
            title = "Completar Cita",
            message = "\u00bfDeseas marcar esta cita como completada?",
            confirmLabel = "Completar",
            dismissLabel = "Volver",
            isDestructive = false,
            onConfirm = {
                viewModel.completeAppointment()
                showCompleteDialog = false
            },
            onDismiss = { showCompleteDialog = false }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Cita") },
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
        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (uiState.appointment == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Cita no encontrada",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            val details = uiState.appointment!!
            val appointment = details.appointment
            val pet = details.pet
            val owner = details.owner
            val service = details.service

            val dateFormat = SimpleDateFormat("EEEE dd 'de' MMMM yyyy", Locale("es", "MX"))
            val timeFormat = SimpleDateFormat("HH:mm", Locale("es", "MX"))
            val priceFormat = NumberFormat.getCurrencyInstance(Locale("es", "MX"))
            val startDate = Date(appointment.dateTime)
            val endDate = Date(appointment.endDateTime)

            val isActionable = appointment.status == AppointmentStatus.SCHEDULED ||
                    appointment.status == AppointmentStatus.CONFIRMED

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                // Status Banner
                StatusBanner(status = appointment.status)

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Date & Time Card
                    DetailCard(
                        title = "Fecha y Hora",
                        icon = Icons.Default.CalendarToday
                    ) {
                        DetailRow(
                            label = "Fecha",
                            value = dateFormat.format(startDate)
                                .replaceFirstChar { it.uppercase() }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow(
                            label = "Hora",
                            value = "${timeFormat.format(startDate)} - ${timeFormat.format(endDate)}"
                        )
                    }

                    // Pet Card
                    DetailCard(
                        title = "Mascota",
                        icon = Icons.Default.Pets
                    ) {
                        DetailRow(label = "Nombre", value = pet.name)
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow(
                            label = "Especie",
                            value = when (pet.species) {
                                com.petcare.app.model.enums.Species.DOG -> "Perro"
                                com.petcare.app.model.enums.Species.CAT -> "Gato"
                                com.petcare.app.model.enums.Species.BIRD -> "Ave"
                                com.petcare.app.model.enums.Species.RABBIT -> "Conejo"
                                else -> "Otro"
                            }
                        )
                        if (!pet.breed.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            DetailRow(label = "Raza", value = pet.breed)
                        }
                    }

                    // Owner Card
                    DetailCard(
                        title = "Propietario",
                        icon = Icons.Default.Person
                    ) {
                        DetailRow(
                            label = "Nombre",
                            value = "${owner.firstName} ${owner.lastName}"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = owner.phone,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // Service Card
                    DetailCard(
                        title = "Servicio",
                        icon = Icons.Default.MedicalServices
                    ) {
                        DetailRow(label = "Servicio", value = service.name)
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow(
                            label = "Precio",
                            value = priceFormat.format(service.price)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow(
                            label = "Duraci\u00f3n",
                            value = "${service.durationMinutes} minutos"
                        )
                    }

                    // Notes Section
                    if (!appointment.notes.isNullOrBlank()) {
                        DetailCard(
                            title = "Notas",
                            icon = Icons.Default.Notes
                        ) {
                            Text(
                                text = appointment.notes,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    // Action Buttons
                    if (isActionable) {
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { showCancelDialog = true },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.error
                                ),
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.error
                                )
                            ) {
                                Text("Cancelar Cita")
                            }

                            Button(
                                onClick = { showCompleteDialog = true },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Marcar Completada")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusBanner(status: AppointmentStatus) {
    val (backgroundColor, textColor, label) = when (status) {
        AppointmentStatus.SCHEDULED -> Triple(
            Color(0xFFFFF3E0), Color(0xFFE65100), "Cita Pendiente"
        )
        AppointmentStatus.CONFIRMED -> Triple(
            Color(0xFFE3F2FD), Color(0xFF1565C0), "Cita Confirmada"
        )
        AppointmentStatus.IN_PROGRESS -> Triple(
            Color(0xFFE8F5E9), Color(0xFF2E7D32), "Cita En Curso"
        )
        AppointmentStatus.COMPLETED -> Triple(
            Color(0xFFE8F5E9), Color(0xFF2E7D32), "Cita Completada"
        )
        AppointmentStatus.CANCELLED -> Triple(
            Color(0xFFFFEBEE), Color(0xFFC62828), "Cita Cancelada"
        )
        else -> Triple(
            Color(0xFFF3E5F5), Color(0xFF6A1B9A), "No Asisti\u00f3"
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            StatusChip(status = status)
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }
    }
}

@Composable
private fun DetailCard(
    title: String,
    icon: ImageVector,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun DetailRow(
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
