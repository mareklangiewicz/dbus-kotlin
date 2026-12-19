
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
        implementation("com.github.hypfvieh:dbus-java-utils") // version: the constraint in :dbus-generated
      }
    }
  }
}

// The integration tests read this variable at runtime, so a change has to make the test task rerun.
tasks.withType<Test>().configureEach {
  val integration = providers.environmentVariable("DBUS_INTEGRATION_TESTS").orElse("")
  inputs.property("dbusIntegrationTests", integration)
  // They act on the real system, so an earlier run's result never stands in for a new one.
  outputs.upToDateWhen { integration.get() != "true" }
  outputs.doNotCacheIf("integration tests act on the real system") { integration.get() == "true" }
}
