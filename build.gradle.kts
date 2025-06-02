plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	id("org.springframework.boot") version "3.5.0"
	id("io.spring.dependency-management") version "1.1.7"
	id("org.graalvm.buildtools.native") version "0.10.6"
	kotlin("plugin.noarg") version "1.9.25"
}

group = "com.vzla.travel.pms"
version = "0.0.1-SNAPSHOT"

graalvmNative {
	binaries {
		named("main") {
			buildArgs.addAll(
				// JAXB related initialization
				"--initialize-at-run-time=com.sun.xml.bind",
				"--initialize-at-run-time=org.glassfish.jaxb",
				"--initialize-at-run-time=jakarta.xml.bind",

				// XML processing (your existing configs)
				"--initialize-at-run-time=com.ctc.wstx",
				"--initialize-at-run-time=com.fasterxml.jackson.dataformat.xml",
				"--initialize-at-run-time=com.ctc.wstx.util",
				"--initialize-at-run-time=com.ctc.wstx.api",
				"--initialize-at-run-time=com.ctc.wstx.stax",

				// Additional helpful flags
				"--allow-incomplete-classpath",
				"--enable-url-protocols=http,https",
				"-H:+UnlockExperimentalVMOptions",
				"-H:+ReportExceptionStackTraces",

				// Remove tracing after fixing issues
				"--trace-class-initialization=com.ctc.wstx.api.CommonConfig",
				"--trace-class-initialization=com.ctc.wstx.api.ReaderConfig"

			)
			debug.set(true)
			verbose.set(true)
		}
	}
}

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

extra["springAiVersion"] = "1.0.0"

dependencies {
	implementation("com.fasterxml.jackson.core:jackson-databind")
	implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml")
	implementation("org.springframework.boot:spring-boot-starter-webflux")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("io.projectreactor.kotlin:reactor-kotlin-extensions")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor")
	implementation("org.springframework.ai:spring-ai-starter-mcp-server-webflux")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	developmentOnly("org.springframework.ai:spring-ai-spring-boot-docker-compose")
	annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("io.projectreactor:reactor-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	implementation("jakarta.xml.bind:jakarta.xml.bind-api")
	implementation("org.glassfish.jaxb:jaxb-runtime")
}

noArg {
	annotation("com.vzla.travel.pms.qloapps.mcp.NoArgAnnotation")
}

dependencyManagement {
	imports {
		mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
	}
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}