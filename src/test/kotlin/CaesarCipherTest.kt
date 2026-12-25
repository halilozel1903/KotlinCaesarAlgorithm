import data.datasource.CaesarCipherDataSource
import data.repository.CaesarCipherRepositoryImpl
import domain.usecase.DecryptTextUseCase
import domain.usecase.EncryptTextUseCase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CaesarCipherTest {
    private val repository = CaesarCipherRepositoryImpl(CaesarCipherDataSource())
    private val encrypt = EncryptTextUseCase(repository)
    private val decrypt = DecryptTextUseCase(repository)

    @Test
    fun `moves letters and keeps their case`() {
        assertEquals("Gnlybe Fjvsg", encrypt("Taylor Swift", 13))
        assertEquals("abc XYZ", encrypt("xyz UVW", 3))
    }

    @Test
    fun `decrypting gives the text back for every shift`() {
        val text = "Hello, World! 123"
        for (shift in listOf(0, 1, 25, 26, 27, 1000, Int.MAX_VALUE)) {
            assertEquals(text, decrypt(encrypt(text, shift), shift), "shift $shift")
        }
    }

    @Test
    fun `letters outside A to Z stay as they are`() {
        assertEquals("Ömüs cnu", encrypt("Ölür bmt", 1))
        assertEquals("Ünlü ışık", decrypt(encrypt("Ünlü ışık", 7), 7))
    }

    @Test
    fun `a negative shift is refused`() {
        assertFailsWith<IllegalArgumentException> { encrypt("abc", -1) }
        assertFailsWith<IllegalArgumentException> { decrypt("abc", -1) }
    }
}
