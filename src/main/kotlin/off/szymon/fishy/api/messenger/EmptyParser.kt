package off.szymon.fishy.api.messenger

class EmptyParser : MessageParser {

    override fun parse(string: String): String {
        return string
    }

}