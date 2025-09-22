package off.szymon.fishy.api.messenger.parser

import net.kyori.adventure.audience.Audience

/**
 * A parser implementation that performs no modifications to the input string.
 * This parser simply returns the input string as-is.
 */
class EmptyParser : MessageParser {

    /**
     * Parses the given string and returns it without any modifications.
     *
     * @param string The input string to be parsed.
     * @return The input string, unchanged.
     */
    override fun parse(string: String, audience: Audience): String {
        return string
    }

}