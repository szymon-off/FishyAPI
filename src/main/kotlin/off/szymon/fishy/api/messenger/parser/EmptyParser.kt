/*
 * FishyAPI
 * Copyright (c) 2026.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * See the LICENSE file in the project root for details.
 */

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