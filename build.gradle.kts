import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    jacoco
    `jvm-test-suite`

    alias(libs.plugins.sonar)
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
    alias(libs.plugins.spotless)

    alias(libs.plugins.vUpdate)
    alias(libs.plugins.vcUpdate)

// alias(libs.plugins.graalvm.native)
}

// This is so that we will check for changes to SNAPSHOT version every 2 minutes
configurations {
    all {
        resolutionStrategy.cacheChangingModulesFor(1, "seconds")
    }
    implementation.configure {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-tomcat")
    }
}

/**
 * Build/Run Dependencies
 */
dependencies {
    repositories {
        mavenCentral()

        maven {
            name = "embabel-release"
            url = uri("https://repo.embabel.com/artifactory/libs-release")
        }

        maven {
            name = "embabel-snapshots"
            url = uri("https://repo.embabel.com/artifactory/libs-snapshot")
            mavenContent {
                snapshotsOnly()
            }
        }

        maven {
            name = "Spring Milestones"
            url = uri("https://repo.spring.io/milestone")
        }
    }

    // Bundles
    implementation(libs.bundles.kotlin.core)
    implementation(libs.bundles.embable.client) {
        exclude(group = "com.embabel.agent", module = "embabel-agent-mcpserver")
        exclude(group = "com.embabel.agent", module = "embabel-agent-shell")
    }
    implementation(libs.bundles.spring.boot.core)
    implementation(libs.bundles.spring.boot.web)
    implementation(libs.bundles.spring.ai)
    implementation(libs.bundles.aws)

    // Individual dependencies
    developmentOnly(libs.spring.boot.devtools)
    runtimeOnly(libs.bundles.prometheus)
    annotationProcessor(libs.spring.boot.configuration.processor)

    // Testing
    testImplementation(libs.bundles.testing.core)
    testImplementation(libs.bundles.testing.mockk)
    testImplementation(libs.bundles.testing.embable)
}

// This is so that we will check for changes to SNAPSHOT version every 2 minutes
configurations.all {
    resolutionStrategy.cacheChangingModulesFor(0, "seconds")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(libs.versions.java.get()))
        vendor.set(JvmVendorSpec.GRAAL_VM)
    }
}

tasks.dependencyUpdates {
    checkForGradleUpdate = true
    outputFormatter = "json"
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.fromTarget(libs.versions.java.get()))
        freeCompilerArgs =
            listOf(
                "-Xjsr305=strict",
                "-opt-in=kotlin.contracts.ExperimentalContracts",
                "-opt-in=kotlin.time.ExperimentalTime",
                "-opt-in=kotlin.RequiresOptIn",
                "-Xwhen-guards",
                "-Xmulti-dollar-interpolation",
                "-Xannotation-default-target=param-property",
            )
    }
}

tasks.bootBuildImage {
    setProperty("imageName", "${project.name}:latest")//${project.gitShortHash}")
    dependsOn.addAll(listOf("build"))
//    if (!isNative) {
//        builder = "paketobuildpacks/builder-jammy-buildpackless-base:latest"
//        buildpacks = listOf("docker.io/paketobuildpacks/java")
//    }
}

tasks.bootRun {
    jvmArgs = listOf("--enable-native-access=ALL-UNNAMED", "-Dspring.devtools.restart.enabled=false")
}

/**
 * Spotless Configuration
 */
spotless {
    kotlin {
        ktlint(libs.versions.ktlint.get())
    }
    kotlinGradle {
        ktlint(libs.versions.ktlint.get())
    }
}

/**
 * JaCoCo Configuration - Code Coverage
 */
jacoco {
    toolVersion = libs.versions.jacoco.get()
}

tasks.jacocoTestReport {
    classDirectories.setFrom(
        files(
            classDirectories.files.map {
                fileTree(it) {}
            },
        ),
    )
    reports {
        html.required.set(true)
        xml.required.set(true)
        csv.required.set(false)
    }
}

sonar {
    properties {
        property("sonar.projectKey", name)
    }
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = TestExceptionFormat.FULL
    }
    finalizedBy(tasks.jacocoTestReport)
    extensions.configure(JacocoTaskExtension::class) {
        destinationFile =
            layout.buildDirectory
                .file("jacoco/jacoco.exec")
                .get()
                .asFile
    }
}
