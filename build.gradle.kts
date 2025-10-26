plugins {
    id("com.refinedmods.refinedarchitect.root")
    id("com.refinedmods.refinedarchitect.neoforge")
}

refinedarchitect {
    sonarQube("refinedmods_refinedstorage-rei-integration", "refinedmods")
}

subprojects {
    group = "com.refinedmods.refinedstorage"
}
