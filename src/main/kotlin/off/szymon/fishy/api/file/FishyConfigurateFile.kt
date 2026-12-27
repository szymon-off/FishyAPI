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
import java.io.File
import java.nio.file.Path

/**
 * Base class for working with Configurate-backed configuration files.
 *
 * This class handles:
 * - file creation (if missing),
 * - loader initialization,
 * - loading and saving the root node.
 *
 * Loader creation is delegated to [builderFactory], making the class universal
 * for any Configurate loader type (YAML, HOCON, JSON, etc.).
 *
 * @param L The loader type (e.g. [YamlConfigurationLoader][org.spongepowered.configurate.yaml.YamlConfigurationLoader]).
 * @param N The node type used by the loader (e.g [CommentedConfigurationNode][org.spongepowered.configurate.CommentedConfigurationNode]).
 * @param B The builder type used to construct the loader (e.g [YamlConfigurationLoader.Builder][org.spongepowered.configurate.yaml.YamlConfigurationLoader.Builder]).
 *
 * @param fileName Name of the configuration file.
 * @param directory Directory where the file is located.
 * @param builderFactory Factory function that returns a fresh loader builder. The [path] and default options will be applied (and overridden) automatically.
 * @param header Optional file header text.
 */
open class FishyConfigurateFile<
    L : AbstractConfigurationLoader<N>,
    N : ScopedConfigurationNode<N>,
    B : AbstractConfigurationLoader.Builder<B, L>
>(
    val fileName: String,
    val directory: Path,
    val builderFactory: () -> B,
    val header: String = ""
) {

    /** Full absolute path to the configuration file. */
    val path: Path = directory.resolve(fileName)

    /** Java IO representation of the file. */
    val file: File = path.toFile()

    /**
     * The Configurate loader created using the provided [builderFactory].
     *
     * Additional configuration options may be applied via [applyAdditionalOptions].
     */
    protected val loader: L = builderFactory()
        .path(path)
        .defaultOptions { opts ->
            applyAdditionalOptions(
                opts.header(header)
            )
        }
        .build()

    /** The root configuration node. Populated after [load] is called. */
    var root: N

    /**
     * Ensures the file exists and immediately loads the configuration.
     */
    init {
        if (!file.exists()) {
            file.parentFile.mkdirs()
            file.createNewFile()
        }
        root = loader.load()
    }

    /**
     * Loads the configuration from disk into [root].
     *
     * @throws org.spongepowered.configurate.ConfigurateException if loading fails.
     */
    open fun load() {
        root = loader.load()
    }

    /**
     * Saves the current state of [root] to disk.
     *
     * @throws org.spongepowered.configurate.ConfigurateException if saving fails.
     */
    open fun save() {
        loader.save(root)
    }

    /**
     * Allows subclasses to modify the [ConfigurationOptions] used by the loader.
     *
     * By default, this applies:
     * - `shouldCopyDefaults(true)`
     * - a header if provided in the constructor
     *
     * Override to apply custom behavior (e.g. custom serializers, indentation, etc.).
     *
     * @param options The current options.
     * @return The modified options.
     */
    protected open fun applyAdditionalOptions(options: ConfigurationOptions): ConfigurationOptions {
        return options
    }
}
