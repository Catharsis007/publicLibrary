plugins {
	java
	id("org.springframework.boot") version "4.0.2"
	id("io.spring.dependency-management") version "1.1.7"
	id("com.diffplug.spotless") version "6.21.0"
}

group = "com.hollowsoft"
version = "0.0.1-SNAPSHOT"
description = "Library application backend for test app"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-mongodb")
	//implementation("org.springframework.boot:spring-boot-starter-data-rest")
	implementation("org.springframework.boot:spring-boot-starter-jersey")
	implementation("org.springframework.boot:spring-boot-starter-micrometer-metrics")
	implementation("org.springframework.boot:spring-boot-starter-mongodb")
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.0.0") 
	{
		exclude(group = "org.springdoc", module = "springdoc-openapi-data-rest")
	}

	//implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.6.0")
	// implementation("org.springframework.boot:spring-boot-starter-hateoas") {
	// 	exclude(group = "org.springframework.hateoas", module = "spring-hateoas-hal")
	// }
	// implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.1.0") {
	// 	exclude(group = "org.springdoc", module = "springdoc-openapi-data-rest")
	// }
	compileOnly("org.projectlombok:lombok")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	runtimeOnly("io.micrometer:micrometer-registry-otlp")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-data-mongodb-test")
	testImplementation("org.springframework.boot:spring-boot-starter-data-rest-test")
	testImplementation("org.springframework.boot:spring-boot-starter-jersey-test")
	testImplementation("org.springframework.boot:spring-boot-starter-micrometer-metrics-test")
	testImplementation("org.springframework.boot:spring-boot-starter-mongodb-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

spotless {
	java {
		googleJavaFormat("1.17.0")
	}
	format("misc") {
		target("**/*.gradle.kts")
		trimTrailingWhitespace()
		endWithNewline()
	}
}
