package com.petcare.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.relation.OwnerWithPets
import kotlinx.coroutines.flow.Flow

@Dao
interface OwnerDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(owner: OwnerEntity): Long

    @Update
    suspend fun update(owner: OwnerEntity)

    @Delete
    suspend fun delete(owner: OwnerEntity)

    @Query("DELETE FROM owners WHERE owner_id = :ownerId")
    suspend fun deleteById(ownerId: Long)

    @Query("SELECT * FROM owners WHERE owner_id = :ownerId")
    suspend fun getById(ownerId: Long): OwnerEntity?

    @Query("SELECT * FROM owners WHERE owner_id = :ownerId")
    fun getByIdFlow(ownerId: Long): Flow<OwnerEntity?>

    @Query("SELECT * FROM owners ORDER BY last_name ASC, first_name ASC")
    fun getAllFlow(): Flow<List<OwnerEntity>>

    @Query("""
        SELECT * FROM owners
        WHERE first_name LIKE '%' || :query || '%'
           OR last_name  LIKE '%' || :query || '%'
           OR phone      LIKE '%' || :query || '%'
        ORDER BY last_name ASC, first_name ASC
    """)
    fun searchFlow(query: String): Flow<List<OwnerEntity>>

    @Transaction
    @Query("SELECT * FROM owners WHERE owner_id = :ownerId")
    suspend fun getOwnerWithPets(ownerId: Long): OwnerWithPets?

    @Transaction
    @Query("SELECT * FROM owners ORDER BY last_name ASC, first_name ASC")
    fun getAllWithPetsFlow(): Flow<List<OwnerWithPets>>

    @Query("SELECT COUNT(*) FROM owners")
    fun getCountFlow(): Flow<Int>
}
