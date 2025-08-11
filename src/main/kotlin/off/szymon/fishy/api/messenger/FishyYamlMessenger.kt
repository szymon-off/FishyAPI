package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import off.szymon.fishy.api.file.FishyYamlFile
import off.szymon.fishy.api.messenger.parser.EmptyParser
import off.szymon.fishy.api.messenger.parser.MessageParser

class FishyYamlMessenger(var messagesFile: FishyYamlFile, prefix: Component, parser: MessageParser = EmptyParser()) : FishyMessenger(prefix, parser) {

    fun sendMessageFromYamlPath(target: Audience, path: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        sendMessageFromYamlPath(target, messagesFile, path, prefix, parser)
    }

}