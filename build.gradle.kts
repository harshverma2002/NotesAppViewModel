buildscript {
    extra.apply {
        set("nav_version", "2.9.3")
        set("room_version", "2.7.2")
        set("arch_lifecycle_version", "2.9.2")
    }
}
plugins {
    id("com.android.application") version "8.11.1" apply false
    id("com.android.library") version "8.11.1" apply false
    id("org.jetbrains.kotlin.android") version "2.2.0" apply false
    id("androidx.navigation.safeargs") version "2.9.3" apply false
}