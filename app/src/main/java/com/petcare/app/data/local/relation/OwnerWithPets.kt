package com.petcare.app.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.entity.PetEntity

data class OwnerWithPets(
    @Embedded val owner: OwnerEntity,
    @Relation(
        parentColumn = "owner_id",
        entityColumn = "owner_id"
    )
    val pets: List<PetEntity>
)
