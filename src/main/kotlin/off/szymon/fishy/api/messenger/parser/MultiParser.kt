package off.szymon.fishy.api.messenger.parser

import net.kyori.adventure.audience.Audience

/**
 * A [MessageParser] that chains multiple parsers together, applying each one
 * in sequence to the output of the previous parser.
 *
 * This allows composing several parsing/formatting steps (e.g. placeholder
 * resolution, color code translation, legacy formatting) into a single
 * pipeline that can be used wherever a single [MessageParser] is expected.
 *
 * @property parsers the ordered collection of parsers to apply, in iteration order
 */
open class MultiParser(val parsers: Collection<MessageParser>) : MessageParser {

    /**
     * Convenience constructor allowing parsers to be passed as varargs
     * instead of a [Collection].
     *
     * @param parsers the parsers to apply, in the given order
     */
    constructor(vararg parsers: MessageParser) : this(listOf(*parsers))

    /**
     * Parses [string] by passing it through each parser in [parsers] in order,
     * feeding the output of one parser as the input to the next.
     *
     * @param string the original message to parse
     * @param audience the audience the message is being parsed for, made
     *   available to each underlying parser for context-sensitive parsing
     * @return the fully parsed string after all parsers have been applied
     */
    override fun parse(string: String, audience: Audience): String {
        var output = string
        for (parser in parsers) {
            output = parser.parse(output, audience)
        }
        return output
    }

}