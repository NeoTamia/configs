plugins {
    kotlin("jvm") version "2.2.21"
}

group = "re.neotamia"
version = "1.0.0"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}
