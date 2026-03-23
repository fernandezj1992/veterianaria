package com.petcare.app.data.repository

import com.petcare.app.data.local.dao.ServiceDao
import com.petcare.app.data.local.entity.ServiceEntity
import kotlinx.coroutines.flow.Flow

class ServiceRepository(private val serviceDao: ServiceDao) {

    fun getActiveFlow(): Flow<List<ServiceEntity>> = serviceDao.getActiveFlow()

    suspend fun getById(serviceId: Long): ServiceEntity? = serviceDao.getById(serviceId)
}
