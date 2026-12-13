import com.github.jk1.license.LicenseReportExtension
import com.github.jk1.license.render.CsvReportRenderer
import com.github.jk1.license.render.JsonReportRenderer
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.bundling.Jar
import org.gradle.language.jvm.tasks.ProcessResources
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.spongepowered.asm.gradle.plugins.MixinExtension
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

plugins {
    id("eclipse")
    id("idea")
    id("net.minecraftforge.gradle") version "[6.0.16,6.2)"
    id("com.github.jk1.dependency-license-report") version "2.9"
    id("org.jetbrains.kotlin.jvm") version "1.9.22"
    id("org.jetbrains.kotlin.kapt") version "1.9.22"
    id("org.spongepowered.mixin") version "0.7.38"
    id("org.jetbrains.dokka") version "2.3.0"
}

val modId = providers.gradleProperty("mod_id").get()
val modGroupId = providers.gradleProperty("mod_group_id").get()
val modVersion = providers.gradleProperty("mod_version").get()
val mainSourceSet = sourceSets.named("main").get()

group = modGroupId
version = modVersion

base {
    archivesName.set(modId)
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

kotlin {
    jvmToolchain(17)
}

minecraft {
    mappings(
        providers.gradleProperty("mapping_channel").get(),
        providers.gradleProperty("mapping_version").get()
    )

    // Forge development launch configurations and their shared defaults.
    copyIdeResources = true
    runs {
        configureEach {
            workingDirectory = project.file("run").absolutePath
            property("forge.logging.markers", "REGISTRIES")
            property("forge.logging.console.level", "debug")

            mods {
                create(modId) {
                    source(mainSourceSet)
                }
            }
        }

        create("client") {
            property("forge.enabledGameTestNamespaces", modId)
        }

        create("server") {
            property("forge.enabledGameTestNamespaces", modId)
            args("--nogui")
        }

        create("gameTestServer") {
            property("forge.enabledGameTestNamespaces", modId)
        }

        create("data") {
            workingDirectory = project.file("run-data").absolutePath
            args(
                "--mod", modId,
                "--all",
                "--output", file("src/generated/resources/"),
                "--existing", file("src/main/resources/")
            )
        }
    }
}

extensions.configure<MixinExtension>("mixin") {
    add(mainSourceSet, "$modId.refmap.json")
    config("$modId.mixins.json")
}

sourceSets.named("main") {
    resources.srcDir("src/generated/resources")
}

repositories {
    maven {
        name = "Kotlin for Forge"
        url = uri("https://thedarkcolour.github.io/KotlinForForge/")
    }

    maven {
        name = "GeckoLib"
        url = uri("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/")
        content {
            includeGroupByRegex("software\\.bernie.*")
            includeGroup("com.eliotlash.mclib")
        }
    }

    exclusiveContent {
        forRepository {
            maven {
                name = "Modrinth"
                url = uri("https://api.modrinth.com/maven")
            }
        }
        forRepositories(fg.repository)
        filter {
            includeGroup("maven.modrinth")
        }
    }

    mavenCentral()
}

dependencies {
    add("minecraft", "net.minecraftforge:forge:1.20.1-47.4.0")

    add("kapt", "org.spongepowered:mixin:0.8.5:processor")
    add("implementation", "thedarkcolour:kotlinforforge:4.10.0")
    add("implementation", "software.bernie.geckolib:geckolib-forge-1.20.1:4.8.6")
    add("implementation", "com.eliotlash.mclib:mclib:20")
    add("implementation", fg.deobf("maven.modrinth:vu3NZ5Ma:${providers.gradleProperty("epicfight_version").get()}"))
    add("testImplementation", "org.jetbrains.kotlin:kotlin-test:1.9.22")
}

val replaceProperties = mapOf(
    "minecraft_version" to providers.gradleProperty("minecraft_version").get(),
    "minecraft_version_range" to providers.gradleProperty("minecraft_version_range").get(),
    "forge_version" to providers.gradleProperty("forge_version").get(),
    "forge_version_range" to providers.gradleProperty("forge_version_range").get(),
    "loader_version_range" to providers.gradleProperty("loader_version_range").get(),
    "mod_id" to modId,
    "mod_name" to providers.gradleProperty("mod_name").get(),
    "mod_license" to providers.gradleProperty("mod_license").get(),
    "mod_version" to modVersion,
    "mod_authors" to providers.gradleProperty("mod_authors").get(),
    "mod_description" to providers.gradleProperty("mod_description").get()
)

tasks.named<ProcessResources>("processResources") {
    inputs.properties(replaceProperties)

    filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) {
        expand(replaceProperties + ("project" to project))
    }
}

tasks.named<Jar>("jar") {
    manifest {
        attributes(
            mapOf(
                "MixinConfigs" to "modern_fantasy.mixins.json",
                "Specification-Title" to modId,
                "Specification-Vendor" to providers.gradleProperty("mod_authors").get(),
                "Specification-Version" to "1",
                "Implementation-Title" to project.name,
                "Implementation-Version" to archiveVersion.get(),
                "Implementation-Vendor" to providers.gradleProperty("mod_authors").get(),
                "Implementation-Timestamp" to SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ROOT).format(Date())
            )
        )
    }

    finalizedBy("reobfJar")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.withType<KotlinCompile>().configureEach {
    kotlinOptions.jvmTarget = "17"
}

extensions.configure<LicenseReportExtension>("licenseReport") {
    outputDir = layout.buildDirectory.dir("reports/dependency-license").get().asFile.absolutePath
    renderers = arrayOf(JsonReportRenderer(), CsvReportRenderer())
}

dokka {
    dokkaPublications.html {
        moduleName.set("Modern and Fantasy")
    }
    dokkaSourceSets.main {
        includes.from("dokka/module.md")
    }
    pluginsConfiguration.html {
        footerMessage.set("© 2026 神日京国")
    }
}
