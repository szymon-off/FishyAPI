/*
 * FishyAPI
 * Copyright (c) 2026.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * See the LICENSE file in the project root for details.
 */

package off.szymon.fishy.api.file

import org.spongepowered.configurate.ConfigurationOptions
import org.spongepowered.configurate.ScopedConfigurationNode
import org.spongepowered.configurate.loader.AbstractConfigurationLoader
import java.io.IOException
import java.nio.file.Path

/**
 * Extension of [FishyConfigurateFile] that automatically serializes a configuration
 * into a strongly-typed Kotlin/Java object.
 *
 * This class handles:
 * - Loading the underlying node structure,
 * - Converting it into a typed object (`tree`) using Configurate serialization,
 * - Initializing a default object instance when missing,
 * - Writing the typed object back into the node before saving.
 *
 * It acts as a higher-level abstraction on top of Configurate, allowing configuration
 * files to be represented as simple POJOs rather than manually navigating nodes.
 *
 * @param L The loader type (e.g. [YamlConfigurationLoader][org.spongepowered.configurate.yaml.YamlConfigurationLoader]).
 * @param N The node type used by the loader (e.g [CommentedConfigurationNode][org.spongepowered.configurate.CommentedConfigurationNode]).
 * @param B The builder type used to construct the loader (e.g [YamlConfigurationLoader.Builder][org.spongepowered.configurate.yaml.YamlConfigurationLoader.Builder]).
 * @param T The type of the serialized object stored inside the configuration (should be a class annotated with [@ConfigSerializable][org.spongepowered.configurate.objectmapping.ConfigSerializable]).
 *
 * @param fileName Name of the configuration file.
 * @param directory Directory where the configuration file is located.
 * @param builderFactory Factory that returns a fresh loader builder.
 *        Path and default options will be applied automatically.
 * @param clazz The class representing the serialized configuration type.
 * @param header Optional file header text.
 */
open class FishySerializedConfigurateFile<
    L : AbstractConfigurationLoader<N>,
    N : ScopedConfigurationNode<N>,
    B : AbstractConfigurationLoader.Builder<B, L>,
    T : Any
>(
    fileName: String,
    directory: Path,
    builderFactory: () -> B,
    val clazz: Class<T>,
    header: String = ""
) : FishyConfigurateFile<L, N, B>(fileName, directory, builderFactory, header) {

    @Deprecated("This constructor is known to cause issues with reflection package access")
    constructor(fileName: String, directory: Path, builderClass: Class<B>, clazz: Class<T>, header: String = "") :
        this(
            fileName,
            directory,
            { builderClass.getDeclaredConstructor().newInstance() },
            clazz,
            header
        )

    /**
     * The fully-typed configuration object.
     *
     * This object is populated on load and written back to disk on save.
     * It is initialized from the configuration file if possible; otherwise,
     * a new instance is created through its no-argument constructor.
     */
    lateinit var tree: T
        protected set

    init {
        load()
    }

    /**
     * Loads the configuration and deserializes it into the [tree] object.
     *
     * If no serialized data exists in the file, a new instance of [T] is created
     * and immediately written back to disk to ensure the file stays consistent.
     *
     * If the file is missing values that [T] has (e.g. options added in an update), their
     * defaults are written to the file. A file that already has everything is left untouched.
     *
     * @throws IOException If Configurate fails to deserialize the object
     *         or if the class cannot be instantiated.
     */
    override fun load() {
        root = loader.load()
        try {
            val hasStoredData = !root.virtual() && root.childrenMap().isNotEmpty()

            tree = if (hasStoredData) {
                // get() copies the defaults of missing values into root (see shouldCopyDefaults)
                val stored = root.copy()
                val loaded = root.get(clazz) ?: clazz.getDeclaredConstructor().newInstance()
                if (root != stored) loader.save(root)
                loaded
            } else {
                clazz.getDeclaredConstructor().newInstance().also {
                    root.set(clazz, it)
                    loader.save(root)
                }
            }
        } catch (e: Exception) {
            throw IOException("Failed to load configuration for ${clazz.name}", e)
        }
    }

    /**
     * Serializes the typed [tree] object back into the underlying node structure
     * and saves it to disk.
     *
     * @throws org.spongepowered.configurate.ConfigurateException If saving fails.
     */
    override fun save() {
        root.set(clazz, tree)
        super.save()
    }

    /**
     * Applies the base configuration options for serialized configuration files.
     *
     * This enforces:
     * - `shouldCopyDefaults(true)` so missing values in the POJO are written to disk,
     * - Optional additional customization via [applyMoreAdditionalOptions].
     *
     * This override is `final` to ensure consistent behavior for all subclasses.
     *
     * @param options Current configuration options.
     * @return Modified configuration options.
     */
    final override fun applyAdditionalOptions(options: ConfigurationOptions): ConfigurationOptions {
        return applyMoreAdditionalOptions(options.shouldCopyDefaults(true))
    }

    /**
     * Allows subclasses to apply *extra* configuration options beyond the defaults.
     *
     * Useful for:
     * - registering custom serializers,
     * - enabling indentation,
     * - modifying loader-specific behavior.
     *
     * @param options Current configuration options.
     * @return Modified configuration options.
     */
    protected open fun applyMoreAdditionalOptions(options: ConfigurationOptions): ConfigurationOptions {
        return options
    }
}
