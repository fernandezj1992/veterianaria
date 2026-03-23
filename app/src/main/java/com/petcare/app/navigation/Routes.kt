package com.petcare.app.navigation

sealed class Routes(val route: String) {
    data object Home : Routes("home")
    data object PetList : Routes("pets")
    data object PetForm : Routes("pets/form?petId={petId}") {
        fun createRoute(petId: Long? = null): String =
            if (petId != null) "pets/form?petId=$petId" else "pets/form"
    }
    data object PetDetail : Routes("pets/{petId}") {
        fun createRoute(petId: Long): String = "pets/$petId"
    }
    data object OwnerList : Routes("owners")
    data object OwnerForm : Routes("owners/form?ownerId={ownerId}") {
        fun createRoute(ownerId: Long? = null): String =
            if (ownerId != null) "owners/form?ownerId=$ownerId" else "owners/form"
    }
    data object OwnerDetail : Routes("owners/{ownerId}") {
        fun createRoute(ownerId: Long): String = "owners/$ownerId"
    }
    data object ServiceList : Routes("services")
    data object AppointmentList : Routes("appointments")
    data object AppointmentDetail : Routes("appointments/{appointmentId}") {
        fun createRoute(appointmentId: Long): String = "appointments/$appointmentId"
    }
    data object Booking : Routes("booking?petId={petId}") {
        fun createRoute(petId: Long? = null): String =
            if (petId != null) "booking?petId=$petId" else "booking"
    }
}
