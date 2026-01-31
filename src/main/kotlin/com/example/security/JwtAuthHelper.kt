
package com.example.security

import com.example.util.Value3
import com.nimbusds.jose.JWEObject
import com.nimbusds.jose.util.JSONObjectUtils
import com.nimbusds.jwt.JWT
import com.nimbusds.jwt.JWTParser
import com.nimbusds.jwt.PlainJWT
import com.nimbusds.jwt.SignedJWT
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import java.text.ParseException
import java.time.Instant

object JwtAuthHelper {
    /**
     * Parse the JWT *without* validating the signature and set it in SecurityContext.
     * Returns the Spring Jwt (built from Nimbus headers/claims).
     *
     * @throws IllegalArgumentException if token is invalid or encrypted (JWE) and cannot be parsed
     */
    fun setAuthFromRawToken(rawToken: String): Jwt {
        val parsed = parseWithNimbusNoValidate(rawToken)
        val jwt = buildSpringJwt(rawToken, parsed)
        SecurityContextHolder.getContext().authentication = JwtAuthenticationToken(jwt, emptyList())
        return jwt
    }

    fun clear() = SecurityContextHolder.clearContext()

    fun getCurrentUserAuthToken(): Value3 {
        val jwtAuth =
            SecurityContextHolder.getContext().authentication as? JwtAuthenticationToken
                ?: throw IllegalStateException("Authentication is not expected to be null or not a JwtAuthenticationToken")
        return Value3(jwtAuth.token.tokenValue)
    }

    // ---------------- internal ----------------

    data class Parsed(
        val headers: Map<String, Any?>,
        val claims: Map<String, Any?>,
        val issuedAt: Instant?,
        val expiresAt: Instant?,
    )

    /**
     * Parse header & payload via Nimbus without verifying the signature.
     * Supports Plain (alg=none) and Signed JWTs. Rejects encrypted tokens (JWE) unless you add decryption.
     */
    private fun parseWithNimbusNoValidate(raw: String): Parsed {
        val jwt: JWT =
            try {
                JWTParser.parse(raw)
            } catch (e: ParseException) {
                throw IllegalArgumentException("Invalid JWT format", e)
            }

        // Reject encrypted JWTs — you’d need keys to decrypt before claims are available
        require(jwt !is JWEObject) {
            throw IllegalArgumentException("Encrypted (JWE) tokens are not supported without decryption")
        }

        val claimsSet =
            when (jwt) {
                is SignedJWT -> jwt.jwtClaimsSet
                is PlainJWT -> jwt.jwtClaimsSet
                else -> throw IllegalArgumentException("Unsupported JWT type: ${jwt::class.java.simpleName}")
            } ?: throw IllegalArgumentException("Token has no claims")

        val headersMap = JSONObjectUtils.parse(jwt.header.toString()).toMap() // parse header JSON -> Map
        val claimsMap: Map<String, Any?> = claimsSet.claims

        val iat = claimsSet.issueTime?.toInstant()
        val exp = claimsSet.expirationTime?.toInstant()

        return Parsed(headersMap, claimsMap, iat, exp)
    }

    private fun buildSpringJwt(
        raw: String,
        parsed: Parsed,
    ): Jwt =
        Jwt
            .withTokenValue(raw)
            .headers { it.putAll(parsed.headers) }
            .claims { it.putAll(parsed.claims) }
            .apply {
                parsed.issuedAt?.let { issuedAt(it) }
                parsed.expiresAt?.let { expiresAt(it) }
            }.build()
}
