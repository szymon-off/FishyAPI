package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import off.szymon.fishy.api.file.FishySimpleYamlFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser

/**
 * A class for sending messages to audiences with a prefix and a message parser.
 * @property messagesFile The YAML file containing messages.
 * @property prefix The prefix to be prepended to messages.
 * @property parser The parser used to parse messages.
 */
open class FishyYamlMessenger(var messagesFile: FishySimpleYamlFile, prefix: Component, parser: MessageParser = EmptyParser()) : FishyMessenger(prefix, parser) {

    /**
     * Sends a message to the specified audience, retrieving it from a YAML file.
     *
     * @param target The audience to send the message to.
     * @param messagesFile The YAML file containing the messages.
     * @param path The path in the YAML file to retrieve the message from.
     * @param prefix The prefix to prepend to the message. Defaults to the class's prefix.
     * @param parser The parser to use for parsing the message. Defaults to the class's parser.
     * @param escapeMiniMessage Whether to escape MiniMessage tags in the message. Defaults to `false`.
     */
    fun sendMessageFromYamlPath(target: Audience, path: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        sendMessageFromYamlPath(target, messagesFile, path, prefix, parser, escapeMiniMessage)
    }

}