plugins {
    id("com.refinedmods.refinedarchitect.fabric")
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
        name = "Cloth Config, REI"
        url = uri("https://maven.shedaniel.me/")
    }
    maven {
        name = "ModMenu"
        url = uri("https://maven.terraformersmc.com/")
    }
}

refinedarchitect {
    modId = "refinedstorage_rei_integration"
    fabric()
    publishing {
        maven = true
        curseForge = "1230647"
        curseForgeRequiredDependencies = listOf("fabric-api", "refined-storage", "roughly-enough-items")
        modrinth = "RGAJWsc3"
        modrinthRequiredDependencies = listOf("fabric-api", "refined-storage", "rei")
    }
}

base {
    archivesName.set("refinedstorage-rei-integration-fabric")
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
    api("com.refinedmods.refinedstorage:refinedstorage-fabric:${refinedstorageVersion}")
    api("dev.architectury:architectury-fabric:${architecturyVersion}")
    api("me.shedaniel.cloth:cloth-config-fabric:${clothConfigVersion}")
    api("me.shedaniel:RoughlyEnoughItems-fabric:${reiVersion}")
    api("me.shedaniel:RoughlyEnoughItems-api:${reiVersion}")
}
