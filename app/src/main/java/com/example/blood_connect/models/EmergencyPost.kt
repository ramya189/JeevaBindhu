package com.example.blood_connect.models

data class EmergencyPost (
    val hospitalName: String = "",
    val bloodGroup: String = "",
    val patientName: String = "",
    val location: String = "",
    val postedBy: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val donorComing: Boolean = false

)
