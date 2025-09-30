plugins {
	java
	id("org.springframework.boot") version "3.4.4"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

extra["springShellVersion"] = "3.4.0"

dependencies {
	implementation("org.springframework.shell:spring-shell-starter")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.springframework.shell:spring-shell-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
  testImplementation("org.junit.platform:junit-platform-suite-api:1.8.2")
  testImplementation("io.cucumber:cucumber-junit-platform-engine:7.0.0")
  testImplementation("io.cucumber:cucumber-java:7.0.0")
  testImplementation("io.cucumber:cucumber-spring:7.0.0")
  testImplementation("io.cucumber:cucumber-junit:7.0.0")
  testImplementation("org.awaitility:awaitility:4.0.3")
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.shell:spring-shell-dependencies:${property("springShellVersion")}")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
  systemProperty("cucumber.plugin", "pretty")
  systemProperty("cucumber.plugin", "html:build/reports/cucumber.html")
  systemProperty("cucumber.glue", "com.example.demo")
}

tasks.named<org.springframework.boot.gradle.tasks.run.BootRun>("bootRun") {
  standardInput = System.`in`
}
