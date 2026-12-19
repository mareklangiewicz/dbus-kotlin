import org.freedesktop.dbus.types.UInt32
import org.freedesktop.dbus.types.Variant
import org.gnome.Mutter.DisplayConfig.Struct9
import org.junit.jupiter.api.Test
import pl.mareklangiewicz.dbuskotlin.dbusDefaultObjPath
import pl.mareklangiewicz.dbuskotlin.toKotlinStruct
import kotlin.test.assertEquals

/** Pure functions only: no bus connection, safe to run anywhere. */
internal class DBusKotlinUnitTest {

    @Test
    fun defaultObjPathFollowsBusName() =
        assertEquals("/org/freedesktop/NetworkManager", dbusDefaultObjPath("org.freedesktop.NetworkManager"))

    @Test
    fun simpleValuesToKotlinStruct() {
        assertEquals("null", null.toKotlinStruct())
        assertEquals("\"abc\"", "abc".toKotlinStruct())
        assertEquals("listOf(1, UInt32(2))", listOf(1, UInt32(2)).toKotlinStruct())
        assertEquals("mapOf(\"a\" to Variant(true))", mapOf("a" to Variant(true)).toKotlinStruct())
    }

    @Test
    fun generatedStructToKotlinStruct() =
        assertEquals(
            "Struct9(\"DP-2\", \"mode\", mapOf(\"x\" to Variant(false)))",
            Struct9("DP-2", "mode", mapOf("x" to Variant(false))).toKotlinStruct(),
        )
}
