package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import off.szymon.fishy.api.file.FishyYamlFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser

/**
 * A class for sending messages to audiences with a prefix and a message parser.
 * @property messagesFile The YAML file containing messages.
 * @property prefix The prefix to be prepended to messages.
 * @property parser The parser used to parse messages.
 */
class FishyYamlMessenger(var messagesFile: FishyYamlFile, prefix: Component, parser: MessageParser = EmptyParser()) : FishyMessenger(prefix, parser) {

    fun sendMessageFromYamlPath(target: Audience, path: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        sendMessageFromYamlPath(target, messagesFile, path, prefix, parser)
    }

}