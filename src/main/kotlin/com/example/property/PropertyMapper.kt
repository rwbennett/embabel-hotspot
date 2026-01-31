
package com.example.property

import kotlin.reflect.KProperty1
import kotlin.reflect.full.createType
import kotlin.reflect.full.declaredMemberProperties
import kotlin.reflect.full.isSubtypeOf

@SuppressWarnings("kotlin:S6517")
interface PropertyMapper {
    fun outputMap(prefix: String? = null): Map<String, String> {
        val properties = javaClass.kotlin.declaredMemberProperties

        return buildMap {
            properties.forEach { property ->
                if (property.returnType.isSubtypeOf(PropertyMapper::class.createType())) {
                    putAll((property.get(this@PropertyMapper) as PropertyMapper).outputMap("$prefix.${property.name}"))
                } else {
                    put("$prefix.${property.name}", obfuscateProperty(property))
                }
            }
        }
    }

    fun obfuscateProperty(property: KProperty1<PropertyMapper, *>) =
        if (property.annotations.any { it.annotationClass == Obfuscate::class }) {
            "${property.get(this@PropertyMapper)}".obfuscate()
        } else {
            "${property.get(this@PropertyMapper)}"
        }
}
