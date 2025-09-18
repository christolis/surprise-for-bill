import org.gradle.jvm.tasks.Jar
import org.gradle.api.tasks.Copy

plugins {
  java
}

group = "com.billpapat"
version = "0.1.0"

repositories {
  mavenCentral()
  mavenLocal()
  maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")

  maven("https://oss.sonatype.org/content/repositories/snapshots")
  maven("https://oss.sonatype.org/content/repositories/central")
}

dependencies {
  compileOnly("org.spigotmc:spigot-api:1.21.8-R0.1-SNAPSHOT")

  testImplementation("junit:junit:4.13.2")
}

java {
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(21))
  }
}

tasks.test {
  useJUnit()
}

tasks.jar {
  archiveBaseName.set("billpapat-plugin")
}

// Copy the built plugin JAR to the sibling server/plugins directory after build

val serverPluginsDir = rootProject.layout.projectDirectory.dir("../server/plugins")

val jarTask = tasks.named<Jar>("jar")

tasks.register<Copy>("copyPluginJarToServer") {
  dependsOn(jarTask)
  from(jarTask.flatMap { it.archiveFile })
  into(serverPluginsDir)
}

tasks.named("build") {
  finalizedBy("copyPluginJarToServer")
}

