plugins {
    kotlin("jvm") version "2.3.20"

    alias(libs.plugins.commons)
    alias(libs.plugins.dotenv)
    alias(libs.plugins.publish)
}

group = project.property("group") as String
version = project.property("version") as String

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.log4j)
}

kotlin {
    jvmToolchain(21)
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = project.property("artifact") as String

            from(components["java"])
        }
    }

    repositories {
        maven {
            url = uri("https://repo.repsy.io/lyranie/maven")
            credentials {
                username = env.fetch("REPSY_USERNAME", "")
                password = env.fetch("REPSY_PASSWORD", "")
            }
        }
    }
}

tasks {
    publish {
        dependsOn(build)
    }
}
