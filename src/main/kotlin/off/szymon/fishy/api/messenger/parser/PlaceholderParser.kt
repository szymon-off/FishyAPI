package off.szymon.fishy.api.messenger.parser

import net.kyori.adventure.audience.Audience

open class PlaceholderParser(vararg placeholders: Pair<String, String>) : MessageParser {

    constructor(placeholders: Map<String, String>) : this(*placeholders.toList().toTypedArray())

    init {
        for ((key, value) in placeholders) {
            addPlaceholder(key, value)
        }
    }

    val placeholders = mutableMapOf<String, String>()

    fun addPlaceholder(key: String, value: String) {
        placeholders[key] = value
    }

    fun removePlaceholder(key: String) {
        placeholders.remove(key)
    }

    override fun parse(string: String, audience: Audience): String {
        var result = string
        for ((key, value) in placeholders) {
            result = result.replace(key, value)
        }
        return result
    }

}