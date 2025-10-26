buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Android Gradle Plugin (متوافق مع Flutter 3.35.2)
        classpath("com.android.tools.build:gradle:8.6.0")

        // Kotlin Gradle Plugin (نفس الإصدار المستخدم داخل Flutter)
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.24")
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// تغيير مسار مجلد build لتقليل التعارضات مع Flutter tool
val newBuildDir: Directory =
    rootProject.layout.buildDirectory
        .dir("../../build")
        .get()

rootProject.layout.buildDirectory.set(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.set(newSubprojectBuildDir)
}

// بعض المشاريع الفرعية (زي app) لازم تعتمد على بعضها
subprojects {
    project.evaluationDependsOn(":app")
}

// أمر clean المعتاد
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
