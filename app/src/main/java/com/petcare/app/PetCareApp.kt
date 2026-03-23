package com.petcare.app

import android.app.Application
import com.petcare.app.data.local.db.PetCareDatabase
import com.petcare.app.data.repository.AppointmentRepository
import com.petcare.app.data.repository.OwnerRepository
import com.petcare.app.data.repository.PetRepository
import com.petcare.app.data.repository.ServiceRepository

class PetCareApp : Application() {

    val database by lazy { PetCareDatabase.getInstance(this) }

    val ownerRepository by lazy { OwnerRepository(database.ownerDao()) }
    val petRepository by lazy { PetRepository(database.petDao()) }
    val serviceRepository by lazy { ServiceRepository(database.serviceDao()) }
    val appointmentRepository by lazy { AppointmentRepository(database.appointmentDao()) }
}
