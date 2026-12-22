package repository.catalogo

import domain.catalogo.Autor
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.test.assertNotNull
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class AutorRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio(): AutorRepository {
        val armazenamento = JsonFileStorage(diretorioTemporario)
        return AutorRepository(armazenamento)
    }

    private fun criarAutor(): Autor {
        return Autor(
            autorId = 1L,
            nome = "Eça de Queirós",
            nacionalidade = "Portuguesa"
        )
    }

    @Test
    fun guardarECarregarAutores() {
        val repositorio = criarRepositorio()
        val autor = criarAutor()

        repositorio.guardarAutores(listOf(autor))

        val autoresCarregados = repositorio.carregarAutores()

        assertEquals(1, autoresCarregados.size)
        assertEquals("Eça de Queirós", autoresCarregados[0].nome)
        assertEquals(1L, autoresCarregados[0].autorId)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        val repositorio = criarRepositorio()

        val autores = repositorio.carregarAutores()

        assertTrue(autores.isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarAutor() {
        val repositorio = criarRepositorio()

        repositorio.guardarAutores(listOf(criarAutor()))

        val resultado = repositorio.pesquisarPorId(1L)

        assertNotNull(resultado)
        assertEquals("Eça de Queirós", resultado.nome)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNulo() {
        val repositorio = criarRepositorio()

        repositorio.guardarAutores(listOf(criarAutor()))

        val resultado = repositorio.pesquisarPorId(99L)

        assertNull(resultado)
    }

    @Test
    fun verificarExistenciaDeAutor() {
        val repositorio = criarRepositorio()

        repositorio.guardarAutores(listOf(criarAutor()))

        assertTrue(repositorio.existe(1L))
        assertFalse(repositorio.existe(99L))
    }
}