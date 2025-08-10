package off.szymon.fishy.api.messenger

interface MessageParser {

    fun parse(string: String): String

}