package com.example.sistemagestion.model

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("role") val rol: String?,
    @SerializedName("message") val mensaje: String? )
