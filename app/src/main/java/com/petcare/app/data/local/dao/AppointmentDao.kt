package com.petcare.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.petcare.app.data.local.entity.AppointmentEntity
import com.petcare.app.data.local.relation.AppointmentWithDetails
import com.petcare.app.model.enums.AppointmentStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(appointment: AppointmentEntity): Long

    @Update
    suspend fun update(appointment: AppointmentEntity)

    @Query("UPDATE appointments SET status = :status, updated_at = :updatedAt WHERE appointment_id = :appointmentId")
    suspend fun updateStatus(appointmentId: Long, status: AppointmentStatus, updatedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM appointments WHERE appointment_id = :appointmentId")
    suspend fun deleteById(appointmentId: Long)

    @Transaction
    @Query("SELECT * FROM appointments WHERE appointment_id = :appointmentId")
    suspend fun getWithDetails(appointmentId: Long): AppointmentWithDetails?

    @Transaction
    @Query("SELECT * FROM appointments WHERE appointment_id = :appointmentId")
    fun getWithDetailsFlow(appointmentId: Long): Flow<AppointmentWithDetails?>

    @Transaction
    @Query("""
        SELECT * FROM appointments
        WHERE date_time >= :now AND status IN ('SCHEDULED', 'CONFIRMED')
        ORDER BY date_time ASC
    """)
    fun getUpcomingFlow(now: Long): Flow<List<AppointmentWithDetails>>

    @Transaction
    @Query("""
        SELECT * FROM appointments
        WHERE date_time >= :now AND status IN ('SCHEDULED', 'CONFIRMED')
        ORDER BY date_time ASC
        LIMIT :limit
    """)
    fun getUpcomingLimitedFlow(now: Long, limit: Int): Flow<List<AppointmentWithDetails>>

    @Transaction
    @Query("""
        SELECT * FROM appointments
        WHERE status IN ('COMPLETED', 'CANCELLED', 'NO_SHOW')
           OR (date_time < :now AND status NOT IN ('SCHEDULED', 'CONFIRMED'))
        ORDER BY date_time DESC
    """)
    fun getPastFlow(now: Long): Flow<List<AppointmentWithDetails>>

    @Transaction
    @Query("SELECT * FROM appointments WHERE pet_id = :petId ORDER BY date_time DESC")
    fun getByPetIdFlow(petId: Long): Flow<List<AppointmentWithDetails>>

    @Query("""
        SELECT COUNT(*) FROM appointments
        WHERE date_time < :proposedEnd
          AND end_date_time > :proposedStart
          AND status NOT IN ('CANCELLED', 'NO_SHOW')
          AND appointment_id != :excludeId
    """)
    suspend fun countConflicting(proposedStart: Long, proposedEnd: Long, excludeId: Long = 0): Int

    @Query("""
        SELECT COUNT(*) FROM appointments
        WHERE date_time >= :dayStart AND date_time < :dayEnd
          AND status NOT IN ('CANCELLED', 'NO_SHOW')
    """)
    fun getTodayCountFlow(dayStart: Long, dayEnd: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM appointments WHERE status IN ('SCHEDULED', 'CONFIRMED') AND date_time >= :now")
    fun getUpcomingCountFlow(now: Long): Flow<Int>
}
