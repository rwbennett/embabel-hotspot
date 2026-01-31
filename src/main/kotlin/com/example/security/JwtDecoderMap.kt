package com.example.security

import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtException
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder

class JwtDecoderMap {
    private val trustedDecoders: HashMap<String, JwtDecoder> = hashMapOf()
    private val trustedIssuers =
        listOf(
            """.*""".toRegex(),
        )

    fun getDecoder(issuer: String): JwtDecoder = trustedDecoders.getOrPut(issuer) { buildDecoder(issuer) }

    private fun buildDecoder(issuer: String): JwtDecoder =
        validateIssuer(issuer).let { NimbusJwtDecoder.withIssuerLocation(issuer).build() }

    private fun validateIssuer(issuer: String) =
        trustedIssuers.firstOrNull { it.containsMatchIn(issuer) } ?: throw JwtException("Issuer (iss) is not trusted: $issuer")
}
