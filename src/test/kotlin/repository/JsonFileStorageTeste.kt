package repository

import domain.catalogo.Livro
import java.nio.file.Files
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.serialization.builtins.ListSerializer
import org.junit.jupiter.api.io.TempDir

class JsonFileStorageTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private val serializerLivros = ListSerializer(Livro.serializer())

    private fun criarArmazenamento(): JsonFileStorage {
        return JsonFileStorage(diretorioTemporario)
    }

    private fun criarLivro(): Livro {
        return Livro(
            livroId = 1L,
            titulo = "Os Maias",
            isbn = "9789720041234",
            anoPublicacao = 1888,
            sinopse = "Romance de Eça de Queirós.",
            generoId = 1L,
            autorIds = listOf(1L)
        )
    }

    @Test
    fun guardarECarregarDadosCorretamente() {
        val armazenamento = criarArmazenamento()
        val livros = listOf(criarLivro())

        armazenamento.guardar("livros.json", livros, serializerLivros)

        val resultado = armazenamento.carregar(
            "livros.json",
            serializerLivros
        )

        assertEquals(1, resultado?.size)
        assertEquals("Os Maias", resultado?.first()?.titulo)
    }

    @Test
    fun guardarECarregarDevePreservarCaracteresPortugueses() {
        val armazenamento = criarArmazenamento()
        val livros = listOf(criarLivro())

        armazenamento.guardar("livros.json", livros, serializerLivros)

        val conteudo = Files.readString(
            diretorioTemporario.resolve("livros.json")
        )

        assertTrue(conteudo.contains("Eça"))
    }

    @Test
    fun carregarFicheiroInexistenteDeveDevolverNulo() {
        val armazenamento = criarArmazenamento()

        val resultado = armazenamento.carregar(
            "inexistente.json",
            serializerLivros
        )

        assertNull(resultado)
    }

    @Test
    fun verificarExistenciaDoFicheiro() {
        val armazenamento = criarArmazenamento()

        assertFalse(armazenamento.existe("livros.json"))

        armazenamento.guardar(
            "livros.json",
            listOf(criarLivro()),
            serializerLivros
        )

        assertTrue(armazenamento.existe("livros.json"))
    }

    @Test
    fun rejeitarNomeDeFicheiroVazio() {
        val armazenamento = criarArmazenamento()

        assertFailsWith<IllegalArgumentException> {
            armazenamento.guardar("", emptyList<Livro>(), serializerLivros)
        }
    }

    @Test
    fun rejeitarNomeDeFicheiroComDiretorias() {
        val armazenamento = criarArmazenamento()

        assertFailsWith<IllegalArgumentException> {
            armazenamento.guardar(
                "../livros.json",
                emptyList<Livro>(),
                serializerLivros
            )
        }
    }
}
