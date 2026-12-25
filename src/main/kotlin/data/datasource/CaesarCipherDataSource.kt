package data.datasource

class CaesarCipherDataSource {
    fun encrypt(text: String, shift: Int): String =
        text.map { shifted(it, shift) }.joinToString("")

    fun decrypt(text: String, shift: Int): String =
        text.map { shifted(it, -shift) }.joinToString("")

    /** Moves the letters A to Z. Everything else, such as spaces, digits and ü, stays as it is. */
    private fun shifted(char: Char, shift: Int): Char {
        val first = when (char) {
            in 'A'..'Z' -> 'A'
            in 'a'..'z' -> 'a'
            else -> return char
        }
        // mod gives 0 to 25, also for a negative number. The first mod avoids an overflow.
        return first + (char - first + shift.mod(ALPHABET_SIZE)).mod(ALPHABET_SIZE)
    }

    private companion object {
        const val ALPHABET_SIZE = 26
    }
}
