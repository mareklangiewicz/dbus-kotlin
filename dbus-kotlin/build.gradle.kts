
// region [[Basic MPP Lib Build Imports and Plugs]]

import org.jetbrains.kotlin.gradle.dsl.*
import org.jetbrains.kotlin.gradle.plugin.*
import com.vanniktech.maven.publish.*
import pl.mareklangiewicz.defaults.*
import pl.mareklangiewicz.deps.*
import pl.mareklangiewicz.utils.*
import pl.mareklangiewicz.templatefun.*

plugins {
  plugAll(plugs.TemplateFunNoVer, plugs.KotlinMulti, plugs.VannikPublish)
}

// endregion [[Basic MPP Lib Build Imports and Plugs]]

defaultBuildTemplateForBasicMppLib()

kotlin {
  sourceSets {
    jvmMain {
      dependencies {
        api(project(":dbus-generated"))
        implementation(Kotlin.reflect)
        implementation(KotlinX.coroutines_core)
        implementation(Org.Slf4j.simple)
      }
    }
    jvmTest {
      dependencies {
        // Keep in sync with dbus-java in ../dbus-generated/build.gradle.kts
        implementation("com.github.hypfvieh:dbus-java-utils:3.3.2")
      }
    }
  }
}

// The integration tests read this variable at runtime, so a change has to make the test task rerun.
tasks.withType<Test>().configureEach {
  inputs.property("dbusIntegrationTests", providers.environmentVariable("DBUS_INTEGRATION_TESTS").orElse(""))
}
