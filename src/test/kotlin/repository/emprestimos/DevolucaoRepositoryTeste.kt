
package repository.emprestimos

import domain.emprestimos.Devolucao
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class DevolucaoRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        DevolucaoRepository(JsonFileStorage(diretorioTemporario))

    private fun criarDevolucao(id: Long = 1) = Devolucao(
        devolucaoId = id,
        emprestimoId = id + 100,
        dataDevolucao = LocalDate.of(2026, 1, 20),
        observacoes = "Devolução em boas condições"
    )

    @Test
    fun guardarECarregarDevolucoes() {
        val repositorio = criarRepositorio()

        repositorio.guardarDevolucoes(
            listOf(criarDevolucao(1), criarDevolucao(2))
        )

        val carregadas = repositorio.carregarDevolucoes()

        assertEquals(2, carregadas.size)
        assertEquals(1L, carregadas[0].devolucaoId)
        assertEquals(101L, carregadas[0].emprestimoId)
        assertEquals(
            LocalDate.of(2026, 1, 20),
            carregadas[0].dataDevolucao
        )
        assertEquals(
            "Devolução em boas condições",
            carregadas[0].observacoes
        )
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarDevolucoes().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarDevolucao() {
        val repositorio = criarRepositorio()
        repositorio.guardarDevolucoes(listOf(criarDevolucao(1)))

        assertEquals(1L, repositorio.pesquisarPorId(1)?.devolucaoId)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()
        repositorio.guardarDevolucoes(listOf(criarDevolucao(1)))

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeDevolucaoEstaGuardada() {
        val repositorio = criarRepositorio()
        repositorio.guardarDevolucoes(listOf(criarDevolucao(1)))

        assertTrue(repositorio.existe(1))
        assertTrue(!repositorio.existe(99))
    }
}
