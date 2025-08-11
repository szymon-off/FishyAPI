package off.szymon.fishy.api

/**
 * FishyAPI is a utility class that provides access to the version of the Fishy API.
 * It reads the version information from a resource file named "build.properties".
 */
class FishyAPI {
    companion object {
        fun getVersion(): String {
            val resource = object {}.javaClass.getResource("/build.properties")
            return resource
                ?.readText()
                ?.lineSequence()
                ?.firstOrNull { it.startsWith("version=") }
                ?.substringAfter("=")
                ?: "unknown"
        }
    }
}