package off.szymon.fishy.api.messenger.parser

import net.kyori.adventure.audience.Audience

/**
 * An interface for parsing messages for FishyMessengers.
 * Implementations of this interface define how a string message is parsed.
 */
interface MessageParser {

    /**
     * Parses the given string and returns the parsed result.
     *
     * @param string The input string to be parsed.
     * @param audience The audience provided to the FishyMessenger.
     * @return The parsed string.
     */
    fun parse(string: String, audience: Audience): String {
        return parse(string)
    }

    /**
     * Parses the given string and returns the parsed result.
     *
     * @param string The input string to be parsed.
     * @return The parsed string.
     */
    fun parse(string: String): String {
        return parse(string, Audience.empty())
    }

}