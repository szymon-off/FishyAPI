package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import off.szymon.fishy.api.file.FishyYamlFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser

/**
 * A class for sending messages to audiences with a prefix and a message parser.
 * @property prefix The prefix to be prepended to messages.
 * @property parser The parser used to parse messages.
 */
open class FishyMessenger(var prefix: Component, var parser: MessageParser = EmptyParser()) {

    fun sendMessage(target: Audience, message: Component, prefix: Component = this.prefix) {
        target.sendMessage(prefix.append(message))
    }

    fun sendMessage(target: Audience, message: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        var str = message
        if (escapeMiniMessage) {
            str = MiniMessage.miniMessage().escapeTags(str)
        }
        sendMessage(target, MiniMessage.miniMessage().deserialize(parser.parse(str)), prefix)
    }

    fun sendMessageFromYamlPath(target: Audience, messagesFile: FishyYamlFile, path: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        val message = messagesFile.getString(path)
        sendMessage(target, message, prefix, parser, escapeMiniMessage)
    }

}