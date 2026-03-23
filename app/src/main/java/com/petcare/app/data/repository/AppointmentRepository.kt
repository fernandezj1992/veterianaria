package com.petcare.app.data.repository

import com.petcare.app.data.local.dao.AppointmentDao
import com.petcare.app.data.local.entity.AppointmentEntity
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.Flow

class AppointmentRepository(private val appointmentDao: AppointmentDao) {

    fun getUpcomingFlow(now: Long): Flow<List<AppointmentWithDetails>> =
        appointmentDao.getUpcomingFlow(now)

    fun getUpcomingLimitedFlow(now: Long, limit: Int): Flow<List<AppointmentWithDetails>> =
        appointmentDao.getUpcomingLimitedFlow(now, limit)

    fun getPastFlow(now: Long): Flow<List<AppointmentWithDetails>> =
        appointmentDao.getPastFlow(now)

    fun getByPetIdFlow(petId: Long): Flow<List<AppointmentWithDetails>> =
        appointmentDao.getByPetIdFlow(petId)

    fun getWithDetailsFlow(appointmentId: Long): Flow<AppointmentWithDetails?> =
        appointmentDao.getWithDetailsFlow(appointmentId)

    fun getTodayCountFlow(dayStart: Long, dayEnd: Long): Flow<Int> =
        appointmentDao.getTodayCountFlow(dayStart, dayEnd)

    fun getUpcomingCountFlow(now: Long): Flow<Int> =
        appointmentDao.getUpcomingCountFlow(now)

    suspend fun insert(appointment: AppointmentEntity): Long =
        appointmentDao.insert(appointment)

    suspend fun updateStatus(appointmentId: Long, status: AppointmentStatus) =
        appointmentDao.updateStatus(appointmentId, status)

    suspend fun deleteById(appointmentId: Long) =
        appointmentDao.deleteById(appointmentId)

    suspend fun hasConflict(proposedStart: Long, proposedEnd: Long, excludeId: Long = 0): Boolean =
        appointmentDao.countConflicting(proposedStart, proposedEnd, excludeId) > 0
}
