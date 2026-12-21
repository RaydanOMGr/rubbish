plugins {
    id("java")
    id("me.champeau.jmh") version "0.7.3"
}

val jmhIncludes = findProperty("jmhIncludes") as String?

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType(JavaCompile::class).configureEach {
    options.compilerArgs.addAll(listOf(
        "--add-exports", "java.base/jdk.internal.vm.annotation=ALL-UNNAMED",
        "--add-exports", "java.base/jdk.internal.misc=ALL-UNNAMED"
    ))
}

tasks.test {
    useJUnitPlatform()
    jvmArgs(
        "--add-exports=java.base/jdk.internal.misc=ALL-UNNAMED"
    )
}

tasks.jmh {
    if (jmhIncludes != null) {
        includes.set(listOf(jmhIncludes))
    }

    profilers.set(listOf("gc", "comp", "stack", "perfasm", "perfnorm"))
    resultFormat = "JSON"
    resultsFile = project.layout.buildDirectory.file("reports/jmh/results.json")
    warmupIterations = 3
    iterations = 3
    fork = 1
    timeOnIteration = "5s"
    warmup = "5s"
    threads = 4
    jvmArgsAppend.add("-Xms3g")
    jvmArgsAppend.add("-Xmx3g")
    jvmArgsAppend.add("--add-exports=java.base/jdk.internal.misc=ALL-UNNAMED")
}