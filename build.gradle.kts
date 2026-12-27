plugins {
    kotlin("jvm") version libs.versions.kotlin.get()
    id("org.jetbrains.dokka") version "1.9.0"
    `java-library`
    `maven-publish`
}

group = "off.szymon"
// Replaced automatically if built with GitHub Actions or Gradle CLI -PpluginVersion=...
val pluginVersion = project.findProperty("pluginVersion") as String? ?: "0.0.0-UNKNOWN"
version = pluginVersion

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.szymonoff.me/repository/maven-dependencies/")
    maven("https://jitpack.io")
}

dependencies {
    /* Adventure API */
    api("net.kyori:adventure-text-minimessage:${libs.versions.adventure.get()}")

    /* Configurate */
    api("org.spongepowered:configurate-core:${libs.versions.configurate.get()}")
    api("org.spongepowered:configurate-yaml:${libs.versions.configurate.get()}")
    api("org.spongepowered:configurate-gson:${libs.versions.configurate.get()}")
    api("org.spongepowered:configurate-extra-kotlin:${libs.versions.configurate.get()}")
}

/* Generate Version.kt */
val generateVersion by tasks.registering {
    description = "Generates a Version.kt file containing the current plugin version."
    val outputDir = layout.buildDirectory.dir("generated/source/version/kotlin")

    outputs.dir(outputDir)

    doLast {
        val versionFile = outputDir.get().file("Version.kt").asFile
        versionFile.parentFile.mkdirs()
        versionFile.writeText(
            """
            package off.szymon.fishy.api.generated

            object Version {
                const val VERSION: String = "$version"
            }
            """.trimIndent()
        )
    }
}

/* Include the license, named after the library so it doesn't clash when shaded into a plugin */
tasks.withType<Jar>().configureEach {
    from("LICENSE.md") {
        into("META-INF")
        rename { "LICENSE-FishyAPI.md" }
    }
}

/* Generate Sources Jar */
val sourcesJar by tasks.registering(Jar::class) {
    archiveClassifier.set("sources")
    from(sourceSets.main.get().allSource)
}

/* Dokka HTML Javadoc Jar */
val dokkaJavadocJar by tasks.registering(Jar::class) {
    dependsOn(tasks.dokkaHtml)
    archiveClassifier.set("javadoc")
    from(tasks.dokkaHtml)
}

artifacts {
    add("archives", sourcesJar)
    add("archives", dokkaJavadocJar)
}

sourceSets {
    named("main") {
        java.srcDirs("src/main/kotlin")
        resources.srcDirs("src/main/resources")
        kotlin.srcDir(generateVersion.map { it.outputs.files.singleFile })
    }
}

tasks.compileKotlin {
    dependsOn(generateVersion)
}

tasks.build {
    dependsOn(sourcesJar, dokkaJavadocJar)
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            artifact(tasks.named("sourcesJar"))
            artifact(tasks.named("dokkaJavadocJar"))
            pom {
                licenses {
                    license {
                        name.set("GPL-3.0")
                        url.set("https://www.gnu.org/licenses/gpl-3.0.html")
                    }
                }
            }
        }
    }
    repositories {
        maven {
            name = "mavenReleases"
            url = uri("https://repo.szymonoff.me/repository/maven-releases/")
            credentials {
                username = project.findProperty("repoUser") as String? ?: System.getenv("REPO_USER")
                password = project.findProperty("repoPassword") as String? ?: System.getenv("REPO_PASSWORD")
            }
        }
        maven {
            name = "mavenSnapshots"
            url = uri("https://repo.szymonoff.me/repository/maven-snapshots/")
            credentials {
                username = project.findProperty("repoUser") as String? ?: System.getenv("REPO_USER")
                password = project.findProperty("repoPassword") as String? ?: System.getenv("REPO_PASSWORD")
            }
        }
    }
}
