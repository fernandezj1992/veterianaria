package com.petcare.app.data.repository

import com.petcare.app.data.local.dao.OwnerDao
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.relation.OwnerWithPets
import kotlinx.coroutines.flow.Flow

class OwnerRepository(private val ownerDao: OwnerDao) {

    fun getAllFlow(): Flow<List<OwnerEntity>> = ownerDao.getAllFlow()

    fun searchFlow(query: String): Flow<List<OwnerEntity>> = ownerDao.searchFlow(query)

    fun getByIdFlow(ownerId: Long): Flow<OwnerEntity?> = ownerDao.getByIdFlow(ownerId)

    fun getAllWithPetsFlow(): Flow<List<OwnerWithPets>> = ownerDao.getAllWithPetsFlow()

    fun getCountFlow(): Flow<Int> = ownerDao.getCountFlow()

    suspend fun getById(ownerId: Long): OwnerEntity? = ownerDao.getById(ownerId)

    suspend fun getOwnerWithPets(ownerId: Long): OwnerWithPets? = ownerDao.getOwnerWithPets(ownerId)

    suspend fun insert(owner: OwnerEntity): Long = ownerDao.insert(owner)

    suspend fun update(owner: OwnerEntity) = ownerDao.update(owner)

    suspend fun delete(owner: OwnerEntity) = ownerDao.delete(owner)

    suspend fun deleteById(ownerId: Long) = ownerDao.deleteById(ownerId)
}
