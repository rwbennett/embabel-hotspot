
package com.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication
import org.springframework.context.annotation.ReflectiveScan

@SpringBootApplication(scanBasePackages = ["com.example"])
@ConfigurationPropertiesScan("com.example")
@ReflectiveScan("com.example")
class Application

fun main(args: Array<String>) {
    runApplication<Application>(*args)
}
