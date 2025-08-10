package off.szymon.fishy.api.messenger

import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import off.szymon.fishy.api.io.FishyYamlFile

class FishyYamlMessenger(var messagesFile: FishyYamlFile, prefix: Component, parser: MessageParser = EmptyParser()) : FishyMessenger(prefix, parser) {

    fun sendMessageFromFile(target: Audience, path: String, prefix: Component = this.prefix, parser: MessageParser = this.parser, escapeMiniMessage: Boolean = false) {
        val message = messagesFile.getString(path)
        sendMessage(target, message, prefix, parser, escapeMiniMessage)
    }

}