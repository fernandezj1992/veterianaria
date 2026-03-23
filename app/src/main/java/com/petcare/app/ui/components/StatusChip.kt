package com.petcare.app.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.petcare.app.model.enums.AppointmentStatus

@Composable
fun StatusChip(
    status: AppointmentStatus,
    modifier: Modifier = Modifier
) {
    val (label, containerColor, contentColor) = when (status) {
        AppointmentStatus.SCHEDULED -> Triple("Pendiente", Color(0xFFFFF3E0), Color(0xFFE65100))
        AppointmentStatus.CONFIRMED -> Triple("Confirmada", Color(0xFFE3F2FD), Color(0xFF1565C0))
        AppointmentStatus.IN_PROGRESS -> Triple("En curso", Color(0xFFE8F5E9), Color(0xFF2E7D32))
        AppointmentStatus.COMPLETED -> Triple("Completada", Color(0xFFE8F5E9), Color(0xFF2E7D32))
        AppointmentStatus.CANCELLED -> Triple("Cancelada", Color(0xFFFFEBEE), Color(0xFFC62828))
        else -> Triple("No asistió", Color(0xFFF3E5F5), Color(0xFF6A1B9A))
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = containerColor
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = contentColor
        )
    }
}
