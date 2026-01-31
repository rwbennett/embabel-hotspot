
package com.example.security

import com.example.tool.McpSecurityContextHolder
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import mu.KotlinLogging
import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

private val LOGGER = KotlinLogging.logger { }

/**
 * A filter that captures the JWT token from the Spring Security context immediately after
 * authentication and stores it in the McpSecurityContextHolder for propagation to MCP tool
 * execution threads.
 *
 * This filter runs after Spring Security's filter chain to ensure the SecurityContext is
 * populated with the authenticated JWT. Spring Security's FilterChainProxy runs at
 * SecurityProperties.DEFAULT_FILTER_ORDER (Ordered.LOWEST_PRECEDENCE - 100), so we use
 * LOWEST_PRECEDENCE - 99 to run just after it.
 *
 * The token will be propagated to worker threads via ReactorElasticBoundConfig's scheduler hook.
 */
@Component
@Order(Ordered.LOWEST_PRECEDENCE - 99) // Run after Spring Security filter chain
class McpSecurityContextFilter : OncePerRequestFilter() {
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain,
    ) {
        try {
            // Extract and store JWT token from SecurityContext before any async processing
            val authentication = SecurityContextHolder.getContext().authentication
            if (authentication is JwtAuthenticationToken) {
                val tokenValue = authentication.token.tokenValue
                McpSecurityContextHolder.set(tokenValue)
                LOGGER.debug { "Captured JWT token for MCP context propagation on path: ${request.requestURI}" }
            }
            filterChain.doFilter(request, response)
        } finally {
            // Clear the holder after request completes to prevent memory leaks
            // Note: The tool execution may have already cleared it, but this ensures cleanup
            McpSecurityContextHolder.clear()
        }
    }

    override fun shouldNotFilter(request: HttpServletRequest): Boolean {
        // Only apply to MCP endpoints that need token propagation
        val path = request.requestURI
        return !path.contains("/mcp/") && !path.contains("/sse")
    }
}
