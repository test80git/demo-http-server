plugins {
    id("java")
}

group = "ru.kuz"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}




dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

//// ✅ НАСТРОЙКА UTF-8 ДЛЯ КОМПИЛЯЦИИ
//tasks.withType(JavaCompile::class.java) {
//    options.encoding = "UTF-8"
//}
//
//// ✅ НАСТРОЙКА UTF-8 ДЛЯ ДОКУМЕНТАЦИИ
//tasks.withType(Javadoc::class.java) {
//    options.encoding = "UTF-8"
//}

// Создание толстого JAR-файла
tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "ru.kuz.http.server.HttpServer"
        )
    }
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

// Задача для запуска сервера
tasks.register<JavaExec>("runServer") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("ru.kuz.http.server.HttpServer")
}