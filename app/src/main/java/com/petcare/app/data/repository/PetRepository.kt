package com.petcare.app.data.repository

import com.petcare.app.data.local.dao.PetDao
import com.petcare.app.data.local.entity.PetEntity
import com.petcare.app.data.local.relation.PetWithOwner
import kotlinx.coroutines.flow.Flow

class PetRepository(private val petDao: PetDao) {

    fun getAllFlow(): Flow<List<PetEntity>> = petDao.getAllFlow()

    fun getAllWithOwnerFlow(): Flow<List<PetWithOwner>> = petDao.getAllWithOwnerFlow()

    fun getByOwnerIdFlow(ownerId: Long): Flow<List<PetEntity>> = petDao.getByOwnerIdFlow(ownerId)

    fun searchFlow(query: String): Flow<List<PetEntity>> = petDao.searchFlow(query)

    fun getByIdFlow(petId: Long): Flow<PetEntity?> = petDao.getByIdFlow(petId)

    fun getCountFlow(): Flow<Int> = petDao.getCountFlow()

    suspend fun getById(petId: Long): PetEntity? = petDao.getById(petId)

    suspend fun getWithOwner(petId: Long): PetWithOwner? = petDao.getWithOwner(petId)

    suspend fun insert(pet: PetEntity): Long = petDao.insert(pet)

    suspend fun update(pet: PetEntity) = petDao.update(pet)

    suspend fun delete(pet: PetEntity) = petDao.delete(pet)

    suspend fun deleteById(petId: Long) = petDao.deleteById(petId)
}
