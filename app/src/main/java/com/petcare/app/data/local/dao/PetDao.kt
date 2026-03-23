package com.petcare.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.petcare.app.data.local.entity.PetEntity
import com.petcare.app.data.local.relation.PetWithOwner
import kotlinx.coroutines.flow.Flow

@Dao
interface PetDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(pet: PetEntity): Long

    @Update
    suspend fun update(pet: PetEntity)

    @Delete
    suspend fun delete(pet: PetEntity)

    @Query("DELETE FROM pets WHERE pet_id = :petId")
    suspend fun deleteById(petId: Long)

    @Query("SELECT * FROM pets WHERE pet_id = :petId")
    suspend fun getById(petId: Long): PetEntity?

    @Query("SELECT * FROM pets WHERE pet_id = :petId")
    fun getByIdFlow(petId: Long): Flow<PetEntity?>

    @Query("SELECT * FROM pets ORDER BY name ASC")
    fun getAllFlow(): Flow<List<PetEntity>>

    @Query("SELECT * FROM pets WHERE owner_id = :ownerId ORDER BY name ASC")
    fun getByOwnerIdFlow(ownerId: Long): Flow<List<PetEntity>>

    @Query("""
        SELECT * FROM pets
        WHERE name LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun searchFlow(query: String): Flow<List<PetEntity>>

    @Transaction
    @Query("SELECT * FROM pets ORDER BY name ASC")
    fun getAllWithOwnerFlow(): Flow<List<PetWithOwner>>

    @Transaction
    @Query("SELECT * FROM pets WHERE pet_id = :petId")
    suspend fun getWithOwner(petId: Long): PetWithOwner?

    @Query("SELECT COUNT(*) FROM pets")
    fun getCountFlow(): Flow<Int>
}
