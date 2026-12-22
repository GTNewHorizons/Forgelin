plugins {
    kotlin("jvm") version "2.5.0"
    id("com.gtnewhorizons.gtnhconvention")
}

// Shadow source jars too
val shadowSources = configurations.getByName("shadowSources")
tasks.sourcesJar {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(shadowSources.map { zipTree(it) })
}
