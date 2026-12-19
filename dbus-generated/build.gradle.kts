
// region [[Basic JVM Lib Build Imports and Plugs]]

import org.jetbrains.kotlin.gradle.dsl.*
import org.jetbrains.kotlin.gradle.plugin.*
import com.vanniktech.maven.publish.*
import pl.mareklangiewicz.defaults.*
import pl.mareklangiewicz.deps.*
import pl.mareklangiewicz.utils.*
import pl.mareklangiewicz.templatefun.*

plugins {
  plugAll(
    plugs.TemplateFunNoVer, // version comes from the root: a versioned request here fails in composite builds
    plugs.KotlinJvm,
    plugs.VannikPublish,
  )
}

// endregion [[Basic JVM Lib Build Imports and Plugs]]

defaultBuildTemplateForBasicJvmLib {
  // api: the generated interfaces expose dbus-java types. Last 3.x; 4+ breaks the api used here.
  // Keep in sync with dbus-java-utils in ../dbus-kotlin/build.gradle.kts
  add("api", "com.github.hypfvieh:dbus-java:3.3.2")
}
