package com.example.config

import com.embabel.agent.core.Action
import com.embabel.agent.core.AgentProcess
import com.embabel.agent.core.AgentProcessCallback
import org.springframework.context.annotation.Scope
import org.springframework.security.core.context.SecurityContext
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component

@Component
@Scope("prototype")
class SecurityContextAgentProcessCallback : AgentProcessCallback {
    var securityContext: SecurityContext? = null

    override fun beforeActionLaunched(process: AgentProcess) {
        securityContext = SecurityContextHolder.getContext()
    }

    override fun onActionLaunched(
        process: AgentProcess,
        action: Action,
    ) {
        securityContext?.let {
            SecurityContextHolder.setContext(it)
        }
    }

    override fun onActionCompleted(
        process: AgentProcess,
        action: Action,
    ) {
        SecurityContextHolder.clearContext()
    }
}
