package com.petcare.app.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.petcare.app.data.local.entity.AppointmentEntity
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.entity.PetEntity
import com.petcare.app.data.local.entity.ServiceEntity

data class AppointmentWithDetails(
    @Embedded val appointment: AppointmentEntity,
    @Relation(
        parentColumn = "pet_id",
        entityColumn = "pet_id"
    )
    val pet: PetEntity,
    @Relation(
        parentColumn = "owner_id",
        entityColumn = "owner_id"
    )
    val owner: OwnerEntity,
    @Relation(
        parentColumn = "service_id",
        entityColumn = "service_id"
    )
    val service: ServiceEntity
)
