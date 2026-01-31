
package com.example.security

import com.example.AppProperties
import com.nimbusds.jwt.JWTParser
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtException
import java.time.Instant

class MultiIssuerJwtDecoder(
    private val appProperties: AppProperties,
    private val jwtDecoderMap: JwtDecoderMap = JwtDecoderMap(),
) : JwtDecoder {
    override fun decode(token: String): Jwt {
        try {
            // This just parses, no signature or claim validation is performed
            val unverifiedJwt = JWTParser.parse(token)

            if (!appProperties.authentication.validateToken) {
                return Jwt(
                    token,
                    unverifiedJwt.jwtClaimsSet.issueTime?.toInstant() ?: Instant.EPOCH,
                    unverifiedJwt.jwtClaimsSet.expirationTime?.toInstant() ?: Instant.MAX,
                    unverifiedJwt.header.toJSONObject().mapKeys { it.key.toString() },
                    unverifiedJwt.jwtClaimsSet.claims,
                )
            }

            // Retrieve issuer from claims.
            val issuer = unverifiedJwt.jwtClaimsSet.issuer ?: throw JwtException("Issuer (iss) claim not found")

            // Process the JWT to verify its signature and extract claims
            // includes expiration checks and other validations
            val verifiedJwt = jwtDecoderMap.getDecoder(issuer).decode(token)

            return Jwt(
                token,
                verifiedJwt.issuedAt ?: Instant.EPOCH,
                verifiedJwt.expiresAt ?: Instant.MAX,
                unverifiedJwt.header.toJSONObject().mapKeys { it.key.toString() },
                verifiedJwt.claims,
            )
        } catch (ex: Exception) {
            throw JwtException("Failed to decode JWT", ex)
        }
    }
}
