package off.szymon.fishy.api.file

import org.spongepowered.configurate.CommentedConfigurationNode
import org.spongepowered.configurate.loader.HeaderMode
import org.spongepowered.configurate.yaml.NodeStyle
import org.spongepowered.configurate.yaml.YamlConfigurationLoader
import java.io.File
import java.nio.file.Path

/**
 * A class representing a YAML configuration file using the Configurate library.
 *
 * @property fileName The name of the YAML file. Defaults to "config.yml".
 * @property directory The path of the directory where the YAML file is located.
 * @property header The header comment to be added at the top of the YAML file.
 * @property clazz The class type to which the YAML configuration will be mapped.
 * @property path The resolved path of the YAML file.
 * @property file The `File` object representing the YAML file on the filesystem.
 * @property config The instance of the configuration class populated with data from the YAML file.
 * @constructor Creates a `FishyConfigurateYamlFile` instance and resolves the file path.
 * @param fileName The name of the YAML file. Defaults to "config.yml".
 * @param directory The path of the directory where the YAML file will be created or loaded from.
 * @param header The header comment to be added at the top of the YAML file.
 * @param clazz The class type to which the YAML configuration will be mapped.
 */
@Deprecated(
    message = "FishySerializableConfigurateYamlFile is deprecated and will be removed in future versions. Please use FishySerializedConfigurateFile with appropriate serialization methods instead.",
    level = DeprecationLevel.ERROR, // Will be removed in future versions
    replaceWith = ReplaceWith(
        "FishySerializedConfigurateFile",
        "off.szymon.fishy.api.file.FishySerializedConfigurateFile"
    )
)
open class FishySerializableConfigurateYamlFile<T : Any>(
    val fileName: String = "config.yml",
    val directory: Path,
    val header: String = "",
    val clazz: Class<T>
) {

    val path: Path = directory.resolve(fileName)
    val file: File = path.toFile()

    private val loader: YamlConfigurationLoader = YamlConfigurationLoader.builder()
        .path(path)
        .defaultOptions { opts ->
            opts.shouldCopyDefaults(true)
                .header(header)
                .implicitInitialization(true)
        }
        .indent(2)
        .nodeStyle(NodeStyle.BLOCK)
        .headerMode(HeaderMode.PRESERVE)
        .build()

    lateinit var config: T
        private set

    private lateinit var root: CommentedConfigurationNode

    init {
        load()
    }

    /**
     * Loads the YAML file into memory.
     *
     * This method reads the YAML file, maps its contents to the specified class type,
     * and initializes the `config` property. If the file does not exist, it creates
     * a new instance of the configuration class and saves it to the file.
     */
    fun load() {
        root = loader.load()
        config = root.get(clazz) ?: clazz.getDeclaredConstructor().newInstance()
        root.set(clazz, config)
        loader.save(root)
    }

    /**
     * Saves the current configuration to the YAML file.
     *
     * This method writes the contents of the `config` property to the YAML file.
     */
    fun save() {
        root.set(clazz, config)
        loader.save(root)
    }

    /**
     * Retrieves a specific node from the YAML configuration.
     *
     * @param path The dot-separated path to the desired node.
     * @return The `CommentedConfigurationNode` at the specified path.
     */
    fun getNode(path: String): CommentedConfigurationNode =
        root.node(*path.split(".").toTypedArray())

}