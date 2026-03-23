package com.petcare.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.petcare.app.model.enums.AppointmentStatus

@Entity(
    tableName = "appointments",
    foreignKeys = [
        ForeignKey(
            entity = PetEntity::class,
            parentColumns = ["pet_id"],
            childColumns = ["pet_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = OwnerEntity::class,
            parentColumns = ["owner_id"],
            childColumns = ["owner_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ServiceEntity::class,
            parentColumns = ["service_id"],
            childColumns = ["service_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["pet_id"]),
        Index(value = ["owner_id"]),
        Index(value = ["service_id"]),
        Index(value = ["date_time"]),
        Index(value = ["status"])
    ]
)
data class AppointmentEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "appointment_id")
    val appointmentId: Long = 0,

    @ColumnInfo(name = "pet_id")
    val petId: Long,

    @ColumnInfo(name = "owner_id")
    val ownerId: Long,

    @ColumnInfo(name = "service_id")
    val serviceId: Long,

    @ColumnInfo(name = "date_time")
    val dateTime: Long,

    @ColumnInfo(name = "end_date_time")
    val endDateTime: Long,

    @ColumnInfo(name = "status")
    val status: AppointmentStatus = AppointmentStatus.SCHEDULED,

    @ColumnInfo(name = "notes")
    val notes: String? = null,

    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis()
)
