plugins {
    // AGP 9 compiles Kotlin itself (built-in Kotlin), so there is no kotlin-android plugin: the same build file works
    // standalone and as a project inside OniiDroid and Enginehost, which are on AGP 9 too.
    id("com.android.library") version "9.5.2" apply false
}
