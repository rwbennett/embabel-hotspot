package com.example.property

/**
 * Defines the configuration properties used to control the authentication.
 */
data class AuthenticationProperties(
    val validateToken: Boolean = true,
) : PropertyMapper
