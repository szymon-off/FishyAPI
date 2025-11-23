package off.szymon.fishy.api.file

import org.simpleyaml.configuration.file.YamlConfiguration
import java.io.File
import java.nio.file.Path

/**
 * A class representing a YAML file with utility methods for loading, saving, and modifying its contents.
 *
 * @property fileName The name of the YAML file.
 * @property file The `File` object representing the YAML file on the filesystem.
 * @constructor Creates a `FishyYamlFile` instance and ensures the file exists. If it does not exist, it is created.
 * @param fileName The name of the YAML file.
 * @param path The path of the directory where the YAML file will be created or loaded from.
 */
@Deprecated(
    message = "SimpleYaml is outdated and no longer maintained. FishyAPI will be moving to Configurate for configuration management. Please use FishyConfigurateFile<Yaml> instead.",
    level = DeprecationLevel.ERROR, // Will be removed in future versions
)
open class FishySimpleYamlFile(val fileName: String, path: Path) : YamlConfiguration() {

    val file: File = path.resolve(fileName).toFile()

    /**
     * A class representing a YAML file with utility methods for loading, saving, and modifying its contents.
     *
     * @property fileName The name of the YAML file.
     * @property file The `File` object representing the YAML file on the filesystem.
     * @constructor Creates a `FishyYamlFile` instance and ensures the file exists. If it does not exist, it is created.
     * @param fileName The name of the YAML file.
     * @param path The path of the directory where the YAML file will be created or loaded from.
     * @param resource (OPTIONAL) The resource path to load the YAML file.
     */
    constructor(fileName: String, path: Path, resource: String) : this(fileName, path) {
        if (!file.exists()) {
            javaClass.classLoader.getResourceAsStream(resource)?.use { stream ->
                file.parentFile.mkdirs()
                file.outputStream().use { outputStream ->
                    stream.copyTo(outputStream)
                }
            } ?: throw IllegalArgumentException("Resource $resource not found")
        }
        load(file)
    }

    init {
        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.createNewFile()
        }
        load(file)
    }

    fun save() {
        save(file)
    }

    fun setAndSave(key: String, value: Any) {
        set(key, value)
        save()
    }

    fun reload() {
        load(file)
    }

}