package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import off.szymon.fishy.api.file.FishyConfigurateFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser
import org.spongepowered.configurate.ScopedConfigurationNode
import org.spongepowered.configurate.loader.AbstractConfigurationLoader

/**
 * A class for sending messages to audiences with a prefix and a message parser.
 * @property prefix The prefix to be prepended to messages.
 * @property parser The parser used to parse messages.
 */
open class FishyMessenger(var prefix: Component, var parser: MessageParser = EmptyParser()) {

    /**
     * Sends a message to the specified audience with the given prefix.
     * This method appends the prefix to the message before sending it.
     *
     * @param target The audience to send the message to.
     * @param message The message to be sent as a `Component`.
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     */
    fun sendMessage(target: Audience, message: Component, prefix: Component = this.prefix) {
        target.sendMessage(prefix.append(message))
    }

    /**
     * Sends a message to the specified audience, parsing it from a string.
     * This method will deserialize the string into a `Component` using the provided parser and MiniMessage.
     *
     * @param target The audience to send the message to.
     * @param message The message to be sent as a `String`.
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     * @param parser The parser to use for parsing the message. Defaults to the class's parser.
     * @param escapeMiniMessage Whether to escape MiniMessage tags in the message. Defaults to `false`.
     */
    fun sendMessage(target: Audience, message: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        var str = message
        if (escapeMiniMessage) {
            str = MiniMessage.miniMessage().escapeTags(str)
        }
        sendMessage(target, MiniMessage.miniMessage().deserialize(parser.parse(str, target)), prefix)
    }

    /**
     * Sends a message to the specified audience, parsing it from a string.
     * This method will deserialize the string into a `Component` using the provided parser and MiniMessage.
     *
     * @param target The audience to send the message to.
     * @param message The message to be sent as a `String`.
     * @param parser The parser to use for parsing the message. Defaults to the class's parser.
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     * @param escapeMiniMessage Whether to escape MiniMessage tags in the message. Defaults to `false`.
     */
    fun sendMessage(target: Audience, message: String, parser: MessageParser = this.parser, prefix: Component = this.prefix, escapeMiniMessage: Boolean = false) {
        sendMessage(target, message, prefix, parser, escapeMiniMessage)
    }

    /**
     * Sends a message to the specified audience, retrieving it from a file.
     * This method will deserialize the string from the file into a `Component` using the provided parser and MiniMessage.
     *
     * @param target The audience to send the message to.
     * @param messagesFile The file containing the messages.
     * @param path The path in the file to retrieve the message from.
     * @param def The default message to use if the path is not found.
     * @param throwIfNotFound Whether to throw an exception if the message is not found
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     * @param parser The parser to use for parsing the message. Defaults to the class's parser.
     * @param escapeMiniMessage Whether to escape MiniMessage tags in the message. Defaults to `false`.
     */
    fun <L : AbstractConfigurationLoader<N>, N : ScopedConfigurationNode<N>, B : AbstractConfigurationLoader.Builder<B, L>> sendMessageFromFilePath(
        target: Audience,
        messagesFile: FishyConfigurateFile<L, N, B>,
        vararg path: String,
        def: String = "",
        throwIfNotFound: Boolean = false,
        prefix: Component = this.prefix,
        parser: MessageParser = this.parser,
        escapeMiniMessage: Boolean = false
    ) {
        val message = messagesFile.root.node(path).string ?: run {
            if (throwIfNotFound) {
                throw IllegalArgumentException("Message not found at path: ${path.joinToString(".")}")
            } else def
        }
        sendMessage(target, message, prefix, parser, escapeMiniMessage)
    }

}