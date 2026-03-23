package com.petcare.app.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.petcare.app.data.local.dao.AppointmentDao
import com.petcare.app.data.local.dao.OwnerDao
import com.petcare.app.data.local.dao.PetDao
import com.petcare.app.data.local.dao.ServiceDao
import com.petcare.app.data.local.entity.AppointmentEntity
import com.petcare.app.data.local.entity.OwnerEntity
import com.petcare.app.data.local.entity.PetEntity
import com.petcare.app.data.local.entity.ServiceEntity

@Database(
    entities = [
        OwnerEntity::class,
        PetEntity::class,
        ServiceEntity::class,
        AppointmentEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class PetCareDatabase : RoomDatabase() {

    abstract fun ownerDao(): OwnerDao
    abstract fun petDao(): PetDao
    abstract fun serviceDao(): ServiceDao
    abstract fun appointmentDao(): AppointmentDao

    companion object {
        @Volatile
        private var INSTANCE: PetCareDatabase? = null

        fun getInstance(context: Context): PetCareDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PetCareDatabase::class.java,
                    "petcare_db"
                )
                    .addCallback(PrepopulateCallback)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

private object PrepopulateCallback : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        val services = listOf(
            Triple("Consulta General", "Revisión médica general", Triple(30, 35000.0, "CONSULTATION")),
            Triple("Vacunación", "Aplicación de vacunas", Triple(20, 45000.0, "VACCINATION")),
            Triple("Cirugía", "Procedimiento quirúrgico", Triple(120, 250000.0, "SURGERY")),
            Triple("Limpieza Dental", "Profilaxis dental completa", Triple(60, 120000.0, "DENTAL")),
            Triple("Baño/Grooming", "Baño y arreglo estético", Triple(90, 55000.0, "GROOMING")),
            Triple("Desparasitación", "Desparasitación interna y externa", Triple(15, 30000.0, "PREVENTIVE")),
            Triple("Emergencia", "Atención de urgencia", Triple(60, 150000.0, "EMERGENCY")),
        )
        services.forEach { (name, desc, details) ->
            val (duration, price, category) = details
            db.execSQL(
                """INSERT INTO services (name, description, duration_minutes, price, category, is_active)
                   VALUES ('$name', '$desc', $duration, $price, '$category', 1)"""
            )
        }
    }
}
