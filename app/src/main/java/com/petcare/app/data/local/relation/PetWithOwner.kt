package com.petcare.app.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.entity.PetEntity

data class PetWithOwner(
    @Embedded val pet: PetEntity,
    @Relation(
        parentColumn = "owner_id",
        entityColumn = "owner_id"
    )
    val owner: OwnerEntity
)
