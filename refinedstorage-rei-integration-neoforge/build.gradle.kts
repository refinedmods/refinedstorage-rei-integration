plugins {
    id("com.refinedmods.refinedarchitect.neoforge")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "REI"
        url = uri("https://maven.shedaniel.me/")
    }
    maven {
        name = "Architectury"
        url = uri("https://maven.architectury.dev/")
    }
}

refinedarchitect {
    modId = "refinedstorage_rei_integration"
    neoForge()
    publishing {
        maven = true
        curseForge = "1230647"
        curseForgeRequiredDependencies = listOf("refined-storage", "roughly-enough-items")
        modrinth = "RGAJWsc3"
        modrinthRequiredDependencies = listOf("refined-storage", "rei")
    }
}

base {
    archivesName.set("refinedstorage-rei-integration-neoforge")
}

val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val architecturyVersion = providers.gradleProperty("architecturyVersion").get()
val clothConfigVersion = providers.gradleProperty("clothConfigVersion").get()
val reiVersion = providers.gradleProperty("reiVersion").get()

val commonJava = configurations.named("commonJava")
val commonResources = configurations.named("commonResources")

dependencies {
    compileOnly(project(":refinedstorage-rei-integration-common"))
    commonJava(project(path = ":refinedstorage-rei-integration-common", configuration = "commonJava"))
    commonResources(project(path = ":refinedstorage-rei-integration-common", configuration = "commonResources"))
    api("com.refinedmods.refinedstorage:refinedstorage-neoforge:${refinedstorageVersion}")
    api("dev.architectury:architectury-neoforge:${architecturyVersion}")
    api("me.shedaniel.cloth:cloth-config-neoforge:${clothConfigVersion}")
    api("me.shedaniel:RoughlyEnoughItems-neoforge:${reiVersion}")
}
