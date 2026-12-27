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

open class PlaceholderParser(vararg placeholders: Pair<String, String>) : MessageParser {

    constructor(placeholders: Map<String, String>) : this(*placeholders.toList().toTypedArray())

    val placeholders = mutableMapOf<String, String>()

    init {
        for ((key, value) in placeholders) {
            addPlaceholder(key, value)
        }
    }

    fun addPlaceholder(key: String, value: String) {
        placeholders[key] = value
    }

    fun removePlaceholder(key: String) {
        placeholders.remove(key)
    }

    override fun parse(string: String, audience: Audience): String {
        var result = string
        for ((key, value) in placeholders) {
            result = result.replace(key, value)
        }
        return result
    }

}