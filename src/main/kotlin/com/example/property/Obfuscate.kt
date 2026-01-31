
package com.example.property

@Target(AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class Obfuscate

fun String.obfuscate() =
    if (this.length < 10) {
        "*".repeat(this.length)
    } else {
        this.substring(0, 4) + "..." + this.subSequence(this.length - 4, this.length)
    }
