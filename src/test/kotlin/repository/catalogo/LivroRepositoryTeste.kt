package repository.catalogo

import domain.catalogo.Livro
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class LivroRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio(): LivroRepository {
        val armazenamento = JsonFileStorage(diretorioTemporario)
        return LivroRepository(armazenamento)
    }

    private fun criarLivro(): Livro {
        return Livro(
            livroId = 1L,
            titulo = "Os Maias",
            isbn = "9789720041234",
            anoPublicacao = 1888,
            sinopse = "Um romance de Eça de Queirós.",
            generoId = 1L,
            autorIds = listOf(1L)
        )
    }

    @Test
    fun guardarECarregarLivros() {
        val repositorio = criarRepositorio()
        val livro = criarLivro()

        repositorio.guardarLivros(listOf(livro))

        val livrosCarregados = repositorio.carregarLivros()

        assertEquals(1, livrosCarregados.size)
        assertEquals("Os Maias", livrosCarregados[0].titulo)
        assertEquals(1L, livrosCarregados[0].livroId)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        val repositorio = criarRepositorio()

        val livros = repositorio.carregarLivros()

        assertTrue(livros.isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarLivro() {
        val repositorio = criarRepositorio()
        val livro = criarLivro()

        repositorio.guardarLivros(listOf(livro))

        val resultado = repositorio.pesquisarPorId(1L)

        assertNotNull(resultado)
        assertEquals("Os Maias", resultado.titulo)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNulo() {
        val repositorio = criarRepositorio()

        repositorio.guardarLivros(listOf(criarLivro()))

        val resultado = repositorio.pesquisarPorId(99L)

        assertNull(resultado)
    }

    @Test
    fun verificarExistenciaDeLivro() {
        val repositorio = criarRepositorio()

        repositorio.guardarLivros(listOf(criarLivro()))

        assertTrue(repositorio.existe(1L))
        assertFalse(repositorio.existe(99L))
    }
}