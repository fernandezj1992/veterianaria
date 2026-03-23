package com.petcare.app.data.local.db

import androidx.room.TypeConverter
import com.petcare.app.model.enums.AppointmentStatus
import com.petcare.app.model.enums.ServiceCategory
import com.petcare.app.model.enums.Sex
import com.petcare.app.model.enums.Species

class Converters {

    @TypeConverter
    fun fromSpecies(value: Species): String = value.name

    @TypeConverter
    fun toSpecies(value: String): Species = Species.valueOf(value)

    @TypeConverter
    fun fromSex(value: Sex): String = value.name

    @TypeConverter
    fun toSex(value: String): Sex = Sex.valueOf(value)

    @TypeConverter
    fun fromAppointmentStatus(value: AppointmentStatus): String = value.name

    @TypeConverter
    fun toAppointmentStatus(value: String): AppointmentStatus = AppointmentStatus.valueOf(value)

    @TypeConverter
    fun fromServiceCategory(value: ServiceCategory): String = value.name

    @TypeConverter
    fun toServiceCategory(value: String): ServiceCategory = ServiceCategory.valueOf(value)
}
