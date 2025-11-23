package off.szymon.fishy.api.file

import org.spongepowered.configurate.CommentedConfigurationNode
import org.spongepowered.configurate.loader.HeaderMode
import org.spongepowered.configurate.serialize.TypeSerializer
import org.spongepowered.configurate.yaml.NodeStyle
import org.spongepowered.configurate.yaml.YamlConfigurationLoader
import java.io.File
import java.nio.file.Path

/**
 * A utility class for managing YAML storage files using the Configurate library.
 * This class doesn't use serialization to map the YAML content to a specific class.
 *
 * @property fileName The name of the YAML file.
 * @property directory The directory where the YAML file is stored.
 * @property header An optional header to include in the YAML file.
 * @property path The full path to the YAML file.
 * @property file The `File` object representing the YAML file.
 * @param fileName The name of the YAML file.
 * @param directory The directory where the YAML file is stored.
 * @param header An optional header to include in the YAML file.
 * @constructor Creates a `FishySimpleConfigurateYamlFile` instance and ensures the file exists. If it does not exist, it is created.
 */
@Deprecated(
    message = "FishySimpleConfigurateYamlFile is deprecated and will be removed in future versions. Please use FishyConfigurateFile with appropriate loader and node types instead.",
    level = DeprecationLevel.ERROR, // Will be removed in future versions
    replaceWith = ReplaceWith(
        "FishyConfigurateFile",
        "off.szymon.fishy.api.file.FishyConfigurateFile"
    )
)
open class FishySimpleConfigurateYamlFile(
    val fileName: String,
    val directory: Path,
    val header: String = "",
    vararg additionalSerializers: Pair<Class<*>, TypeSerializer<*>>
) {

    val path: Path = directory.resolve(fileName)
    val file: File = path.toFile()

    private val loader = YamlConfigurationLoader.builder()
        .path(path)
        .defaultOptions { opts ->
            opts.shouldCopyDefaults(true)
                .header(header)
                .implicitInitialization(true)
                .serializers { builder ->
                    for ((clazz, serializer) in additionalSerializers) {
                        @Suppress("UNCHECKED_CAST")
                        builder.register(clazz as Class<Any>, serializer as TypeSerializer<Any>)
                    }
                }
        }
        .indent(2)
        .nodeStyle(NodeStyle.BLOCK)
        .headerMode(HeaderMode.PRESERVE)
        .build()

    private lateinit var root: CommentedConfigurationNode

    init {
        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.createNewFile()
        }
        load()
    }

    /**
     * Loads the YAML configuration from the file into memory.
     */
    fun load() {
        root = loader.load()
    }

    /**
     * Saves the current state of the YAML configuration to the file.
     */
    fun save() {
        loader.save(root)
    }

    /**
     * Retrieves a node from the YAML configuration based on a dot-separated path.
     *
     * @param path The dot-separated path to the desired node.
     * @return The corresponding `CommentedConfigurationNode`.
     */
    fun getNode(path: String): CommentedConfigurationNode =
        root.node(*path.split('.').toTypedArray())

}