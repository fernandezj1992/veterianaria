package com.petcare.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.petcare.app.model.enums.ServiceCategory

@Entity(tableName = "services")
data class ServiceEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "service_id")
    val serviceId: Long = 0,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "description")
    val description: String? = null,

    @ColumnInfo(name = "duration_minutes")
    val durationMinutes: Int,

    @ColumnInfo(name = "price")
    val price: Double,

    @ColumnInfo(name = "category")
    val category: ServiceCategory,

    @ColumnInfo(name = "is_active", defaultValue = "1")
    val isActive: Boolean = true
)
