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