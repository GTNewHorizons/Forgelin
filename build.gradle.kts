plugins {
    id("org.jetbrains.kotlin.jvm")
    id("com.gtnewhorizons.gtnhconvention")
}

// Shadow source jars too
val shadowSources = configurations.getByName("shadowSources")
tasks.sourcesJar {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(shadowSources.map { zipTree(it) })
}
