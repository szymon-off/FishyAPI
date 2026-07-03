package off.szymon.fishy.api.messenger.parser

import net.kyori.adventure.audience.Audience

open class MultiParser(val parsers: Collection<MessageParser>) : MessageParser {

    constructor(vararg parsers: MessageParser) : this(listOf(*parsers))

    override fun parse(string: String, audience: Audience): String {
        var output = string
        for (parser in parsers) {
            output = parser.parse(output, audience)
        }
        return output
    }

}