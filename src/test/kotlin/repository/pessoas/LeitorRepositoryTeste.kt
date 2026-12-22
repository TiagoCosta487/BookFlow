
package repository.pessoas

import domain.pessoas.Leitor
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class LeitorRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        LeitorRepository(JsonFileStorage(diretorioTemporario))

    private fun criarLeitor(id: Long = 1) = Leitor(
        pessoaId = id,
        nome = "Leitor $id",
        contaId = id + 100,
        dataRegisto = LocalDate.of(2026, 1, 10),
        telefone = "912345678"
    )

    @Test
    fun guardarECarregarLeitores() {
        val repositorio = criarRepositorio()
        val ativo = criarLeitor(1)
        val inativo = criarLeitor(2).apply {
            desativar()
        }

        repositorio.guardarLeitores(listOf(ativo, inativo))

        val carregados = repositorio.carregarLeitores()

        assertEquals(2, carregados.size)
        assertEquals("Leitor 1", carregados[0].nome)
        assertEquals(LocalDate.of(2026, 1, 10), carregados[0].dataRegisto)
        assertTrue(carregados[0].ativo)
        assertFalse(carregados[1].ativo)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarLeitores().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarLeitor() {
        val repositorio = criarRepositorio()
        repositorio.guardarLeitores(listOf(criarLeitor(1)))

        assertEquals("Leitor 1", repositorio.pesquisarPorId(1)?.nome)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()
        repositorio.guardarLeitores(listOf(criarLeitor(1)))

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeLeitorEstaGuardado() {
        val repositorio = criarRepositorio()
        repositorio.guardarLeitores(listOf(criarLeitor(1)))

        assertTrue(repositorio.existe(1))
        assertFalse(repositorio.existe(99))
    }
}
