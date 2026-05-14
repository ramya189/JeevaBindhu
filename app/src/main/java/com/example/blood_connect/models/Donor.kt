package com.example.blood_connect.models

data class Donor (
    val name: String = "",
    val phone: String = "",
    val bloodGroup: String = "",
    val age: Int = 0,
    val location: String = "",
    val available: Boolean = true,
    val lastDonationDate: Long = 0L
)
