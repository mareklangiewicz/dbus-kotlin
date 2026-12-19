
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
  val dbusJavaVer = "3.3.2"
  add("api", "com.github.hypfvieh:dbus-java:$dbusJavaVer")
  // Gives dbus-java-utils the same version wherever :dbus-generated is used (the tests in :dbus-kotlin).
  constraints { add("api", "com.github.hypfvieh:dbus-java-utils:$dbusJavaVer") }
}
