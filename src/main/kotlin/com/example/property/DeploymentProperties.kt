package com.example.property

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding
import org.springframework.boot.actuate.info.Info
import org.springframework.boot.actuate.info.InfoContributor
import org.springframework.boot.context.properties.ConfigurationProperties
import kotlin.collections.toSortedMap

@ConfigurationProperties("deployment")
@RegisterReflectionForBinding
data class DeploymentProperties(
    val environment: String = "",
    val project: String = "",
    val cluster: String = "",
    val namespace: String = "",
    val dnsName: String = "",
    val internalDnsName: String = "",
    val sha: String = "",
) : PropertyMapper,
    InfoContributor {
    override fun contribute(builder: Info.Builder?) {
        builder?.withDetail("Deployment Properties", outputMap("deployment").toSortedMap(PropertyComparator))
    }
}
