package off.szymon.fishy.api.messenger.parser

/**
 * Builder for creating [PlaceholderParser] instances with a mutable set of placeholder values.
 *
 * @param startingPlaceholders Optional map of initial placeholder key-value pairs to populate
 */
open class PlaceholderParserBuilder(startingPlaceholders: Map<String, String> = emptyMap()) {

    /**
     * Storage for placeholder key-value pairs.
     */
    val placeholders: MutableMap<String, String> = mutableMapOf()

    init {
        placeholders.putAll(startingPlaceholders)
    }

    /**
     * Adds or replaces a placeholder entry.
     *
     * @param key The placeholder name to store.
     * @param value The value that should replace the placeholder.
     * @return This builder instance for chaining.
     */
    fun addPlaceholder(key: String, value: String): PlaceholderParserBuilder {
        placeholders[key] = value
        return this
    }

    /**
     * Builds a [PlaceholderParser] using the placeholders collected by this builder.
     *
     * @return A parser configured with the current placeholder map.
     */
    fun build(): PlaceholderParser {
        return PlaceholderParser(placeholders.toMap())
    }

}