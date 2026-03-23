package com.petcare.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.petcare.app.data.local.entity.ServiceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(services: List<ServiceEntity>)

    @Query("SELECT * FROM services WHERE is_active = 1 ORDER BY name ASC")
    fun getActiveFlow(): Flow<List<ServiceEntity>>

    @Query("SELECT * FROM services WHERE service_id = :serviceId")
    suspend fun getById(serviceId: Long): ServiceEntity?

    @Query("SELECT COUNT(*) FROM services")
    suspend fun getCount(): Int
}
