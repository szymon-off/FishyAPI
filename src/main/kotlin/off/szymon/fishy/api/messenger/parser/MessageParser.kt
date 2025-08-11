package off.szymon.fishy.api.messenger.parser

interface MessageParser {

    fun parse(string: String): String

}