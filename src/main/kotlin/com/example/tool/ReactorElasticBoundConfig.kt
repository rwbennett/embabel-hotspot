package com.example.tool

import jakarta.annotation.PostConstruct
import mu.KotlinLogging
import org.springframework.context.annotation.Configuration
import org.springframework.security.core.context.SecurityContext
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import reactor.core.scheduler.Schedulers
import java.util.function.Function

private val LOGGER = KotlinLogging.logger { }

/**
 * This configuration is only needed to propagate the Spring Security context to the MCP tool.
 * At the current time, the security context does not propagate from the connected context.
 * Reference: https://github.com/spring-projects/spring-ai/issues/2506
 * Updated for Spring AI MCP 1.1.0 / MCP SDK 0.10.0 with virtual threads:
 * The McpSecurityContextFilter now captures the token at the HTTP request level and stores it
 * in McpSecurityContextHolder. This hook propagates that token to the loomBoundedElastic
 * scheduler threads used by the MCP SDK.
 */
@Configuration
class ReactorElasticBoundConfig {
    @PostConstruct
    fun init() {
        val decorator =
            Function<Runnable, Runnable> { runnable ->
                // First, try to get token from McpSecurityContextHolder (set by McpSecurityContextFilter)
                // Fall back to SecurityContextHolder for backward compatibility
                val token =
                    McpSecurityContextHolder.get()
                        ?: AccessTokenExtractor(SecurityContextHolder.getContext()).extractAccessToken()?.tokenValue

                LOGGER.debug { "Scheduler hook capturing token: ${if (token != null) "present" else "absent"}" }

                Runnable {
                    val previousToken = McpSecurityContextHolder.get()
                    try {
                        McpSecurityContextHolder.set(token)
                        runnable.run()
                    } finally {
                        // Restore previous token (if any) instead of clearing
                        // This supports nested scheduling scenarios
                        if (previousToken != null) {
                            McpSecurityContextHolder.set(previousToken)
                        } else {
                            McpSecurityContextHolder.clear()
                        }
                    }
                }
            }
        Schedulers.onScheduleHook("McpBoundedElasticHook", decorator)
    }
}

object McpSecurityContextHolder {
    private val holder = InheritableThreadLocal<String>()

    fun get(): String? = holder.get()

    fun set(token: String?) {
        holder.set(token)
    }

    fun clear() {
        holder.remove()
    }
}

class AccessTokenExtractor(
    private val securityContext: SecurityContext,
) {
    fun extractAccessToken(): Jwt? {
        val authentication = securityContext.authentication
        if (authentication !is JwtAuthenticationToken) return null
        return authentication.token
    }
}
