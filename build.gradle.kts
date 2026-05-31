plugins {
    id("java")
}

group = "com.automation"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.seleniumhq.selenium:selenium-java:4.18.1")
    testImplementation("org.slf4j:slf4j-simple:2.0.12")
    testImplementation("io.github.bonigarcia:webdrivermanager:5.7.0")
    testImplementation("org.testng:testng:7.9.0")
    testImplementation("io.rest-assured:rest-assured:5.4.0")
    testImplementation("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    testImplementation("com.aventstack:extentreports:5.1.1")
    testCompileOnly("org.projectlombok:lombok:1.18.32")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.32")
}
tasks.test {
    useTestNG()
}