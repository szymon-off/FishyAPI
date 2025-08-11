package off.szymon.fishy.api.messenger.parser

class EmptyParser : MessageParser {

    override fun parse(string: String): String {
        return string
    }

}