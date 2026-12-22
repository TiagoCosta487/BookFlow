
package repository

import domain.emprestimos.Exemplar
import domain.emprestimos.EstadoExemplar
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.emprestimos.ExemplarRepository

class ExemplarRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio(): ExemplarRepository {
        return ExemplarRepository(
            JsonFileStorage(diretorioTemporario)
        )
    }

    @Test
    fun guardarECarregarExemplares() {
        val repositorio = criarRepositorio()

        val disponivel = Exemplar(1, 10, "BAR001")

        val emprestado = Exemplar(2, 10, "BAR002")
        emprestado.emprestar()

        val indisponivel = Exemplar(3, 11, "BAR003")
        indisponivel.marcarIndisponivel()

        val inativo = Exemplar(4, 11, "BAR004")
        inativo.desativar()

        repositorio.guardarExemplares(
            listOf(disponivel, emprestado, indisponivel, inativo)
        )

        val carregados = repositorio.carregarExemplares()

        assertEquals(4, carregados.size)

        assertEquals(EstadoExemplar.DISPONIVEL, carregados[0].estado)
        assertEquals(EstadoExemplar.EMPRESTADO, carregados[1].estado)
        assertEquals(EstadoExemplar.INDISPONIVEL, carregados[2].estado)

        assertTrue(carregados[0].ativo)
        assertTrue(carregados[1].ativo)
        assertTrue(carregados[2].ativo)
        assertFalse(carregados[3].ativo)

        assertEquals(4L, carregados[3].exemplarId)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        val repositorio = criarRepositorio()

        assertTrue(repositorio.carregarExemplares().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarExemplar() {
        val repositorio = criarRepositorio()

        repositorio.guardarExemplares(
            listOf(Exemplar(1, 10, "BAR001"))
        )

        val resultado = repositorio.pesquisarPorId(1)

        assertNotNull(resultado)
        assertEquals("BAR001", resultado.codigoBarras)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()

        repositorio.guardarExemplares(
            listOf(Exemplar(1, 10, "BAR001"))
        )

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeExemplarEstaGuardado() {
        val repositorio = criarRepositorio()

        repositorio.guardarExemplares(
            listOf(Exemplar(1, 10, "BAR001"))
        )

        assertTrue(repositorio.existe(1))
        assertFalse(repositorio.existe(99))
    }
}


