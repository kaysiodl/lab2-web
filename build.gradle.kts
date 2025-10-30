plugins {
    id("java")
    id("war")
    id("io.freefair.lombok") version "9.0.0"
}

group = "ru.kaysiodl.project"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:3.0.0")
    implementation("org.glassfish.web:jakarta.servlet.jsp.jstl:3.0.1")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")
    compileOnly("jakarta.servlet.jsp:jakarta.servlet.jsp-api:3.1.0")
    compileOnly("jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:3.0.0")

    implementation("com.google.code.gson:gson:2.13.2")
}

tasks.test {
    useJUnitPlatform()
}

tasks.war {
    archiveFileName.set("lab2.war")
}

tasks.register<Copy>("deploy") {
    dependsOn(tasks.war)
    from(tasks.war)
    into("C:/wildfly/wildfly-38.0.0.Final/standalone/deployments/")
}

tasks.register<Delete>("cleanWildFly") {
    delete("C:/wildfly/wildfly-38.0.0.Final/standalone/deployments/lab2.war")
    delete("C:/wildfly/wildfly-38.0.0.Final/standalone/deployments/lab2.war.deployed")
    delete("C:/wildfly/wildfly-38.0.0.Final/standalone/deployments/lab2.war.failed")
}

