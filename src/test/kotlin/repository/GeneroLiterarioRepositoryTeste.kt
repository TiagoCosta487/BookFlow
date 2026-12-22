package repository

import domain.catalogo.GeneroLiterario
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.catalogo.GeneroLiterarioRepository

class GeneroLiterarioRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio(): GeneroLiterarioRepository {
        return GeneroLiterarioRepository(
            JsonFileStorage(diretorioTemporario)
        )
    }

    private fun criarGenero(): GeneroLiterario {
        return GeneroLiterario(
            generoId = 1L,
            nome = "Romance",
            descricao = "Obras de ficção narrativa."
        )
    }

    @Test
    fun guardarECarregarGeneros() {
        val repositorio = criarRepositorio()

        repositorio.guardarGeneros(listOf(criarGenero()))

        val generos = repositorio.carregarGeneros()

        assertEquals(1, generos.size)
        assertEquals("Romance", generos[0].nome)
        assertEquals(1L, generos[0].generoId)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        val repositorio = criarRepositorio()

        assertTrue(repositorio.carregarGeneros().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarGenero() {
        val repositorio = criarRepositorio()

        repositorio.guardarGeneros(listOf(criarGenero()))

        val resultado = repositorio.pesquisarPorId(1L)

        assertNotNull(resultado)
        assertEquals("Romance", resultado.nome)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNulo() {
        val repositorio = criarRepositorio()

        repositorio.guardarGeneros(listOf(criarGenero()))

        assertNull(repositorio.pesquisarPorId(99L))
    }

    @Test
    fun verificarExistenciaDeGenero() {
        val repositorio = criarRepositorio()

        repositorio.guardarGeneros(listOf(criarGenero()))

        assertTrue(repositorio.existe(1L))
        assertFalse(repositorio.existe(99L))
    }
}