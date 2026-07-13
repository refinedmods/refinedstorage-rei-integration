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

val refinedstorageVersion: String by project
val architecturyVersion: String by project
val clothConfigVersion: String by project
val reiVersion: String by project

val commonJava by configurations.existing
val commonResources by configurations.existing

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
