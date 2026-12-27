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

package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import off.szymon.fishy.api.file.FishyConfigurateFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser
import org.spongepowered.configurate.ScopedConfigurationNode
import org.spongepowered.configurate.loader.AbstractConfigurationLoader

/**
 * A class for sending messages to audiences with a prefix and a message parser.
 * @property messagesFile The file containing messages.
 * @property prefix The prefix to be prepended to messages.
 * @property parser The parser used to parse messages.
 */
open class FishyFileMessenger<
    L : AbstractConfigurationLoader<N>,
    N : ScopedConfigurationNode<N>,
    B : AbstractConfigurationLoader.Builder<B, L>
>(
    var messagesFile: FishyConfigurateFile<L,N,B>,
    prefix: Component,
    parser: MessageParser = EmptyParser()
) : FishyMessenger(prefix, parser) {

    /**
     * Sends a message to the specified audience, retrieving it from a YAML file.
     *
     * @param target The audience to send the message to.
     * @param path The path in the file to retrieve the message from.
     * @param def The default message to use if the path is not found.
     * @param throwIfNotFound Whether to throw an exception if the message is not found. Defaults to `false`.
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     * @param parser The parser to use for parsing the message. Defaults to the class's parser.
     * @param escapeMiniMessage Whether to escape MiniMessage tags in the message. Defaults to `false`.
     */
    fun sendMessageFromFilePath(
        target: Audience,
        vararg path: String,
        def: String = "",
        throwIfNotFound: Boolean = false,
        prefix: Component = this.prefix,
        parser: MessageParser = this.parser,
        escapeMiniMessage: Boolean = false
    ) {
        sendMessageFromFilePath(target, messagesFile = messagesFile, path = path, def = def, throwIfNotFound = throwIfNotFound, prefix = prefix, parser = parser, escapeMiniMessage = escapeMiniMessage)
    }

}