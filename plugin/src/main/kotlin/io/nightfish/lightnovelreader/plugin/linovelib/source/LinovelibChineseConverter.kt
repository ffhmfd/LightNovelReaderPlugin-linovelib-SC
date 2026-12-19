package io.nightfish.lightnovelreader.plugin.linovelib.source

/** OpenCC 1.1.9 dictionaries. Longest phrase wins, then the first listed character variant. */
internal object LinovelibChineseConverter {
    private val characters = dictionary("TSCharacters").associate { (key, value) ->
        key.codePointAt(0) to value
    }
    private val phrases = dictionary("TSPhrases").sortedByDescending { it.first.length }
        .groupBy { it.first.codePointAt(0) }

    private fun dictionary(name: String): List<Pair<String, String>> {
        val input = checkNotNull(javaClass.getResourceAsStream("/linovelib_sc/$name.txt"))
        return input.bufferedReader().useLines { lines ->
            lines.map { it.substringBefore('\t') to it.substringAfter('\t').substringBefore(' ') }.toList()
        }
    }

    fun toSimplified(text: String): String = buildString(text.length) {
        var index = 0
        while (index < text.length) {
            val code = text.codePointAt(index)
            val phrase = phrases[code]?.firstOrNull { text.startsWith(it.first, index) }
            if (phrase != null) {
                append(phrase.second)
                index += phrase.first.length
            } else {
                val replacement = characters[code]
                if (replacement == null) appendCodePoint(code) else append(replacement)
                index += Character.charCount(code)
            }
        }
    }
}
