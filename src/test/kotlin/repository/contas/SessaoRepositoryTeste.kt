
package repository.contas

import domain.contas.Sessao
import java.nio.file.Path
import java.time.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class SessaoRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        SessaoRepository(JsonFileStorage(diretorioTemporario))

    @Test
    fun guardarECarregarSessoes() {
        val repositorio = criarRepositorio()

        val inicio = LocalDateTime.of(2026, 1, 10, 10, 0)
        val fim = LocalDateTime.of(2026, 1, 10, 11, 0)

        val ativa = Sessao(
            sessaoId = "S001",
            contaId = 1,
            inicio = inicio
        )

        val terminada = Sessao(
            sessaoId = "S002",
            contaId = 2,
            inicio = inicio,
            fim = fim
        )

        repositorio.guardarSessoes(listOf(ativa, terminada))

        val carregadas = repositorio.carregarSessoes()

        assertEquals(2, carregadas.size)
        assertTrue(carregadas[0].ativa)
        assertFalse(carregadas[1].ativa)
        assertEquals(inicio, carregadas[0].inicio)
        assertEquals(fim, carregadas[1].fim)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarSessoes().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarSessao() {
        val repositorio = criarRepositorio()
        repositorio.guardarSessoes(
            listOf(Sessao("S001", 1))
        )

        assertEquals("S001", repositorio.pesquisarPorId("S001")?.sessaoId)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()
        repositorio.guardarSessoes(
            listOf(Sessao("S001", 1))
        )

        assertNull(repositorio.pesquisarPorId("S999"))
    }

    @Test
    fun existeDeveIndicarSeSessaoEstaGuardada() {
        val repositorio = criarRepositorio()
        repositorio.guardarSessoes(
            listOf(Sessao("S001", 1))
        )

        assertTrue(repositorio.existe("S001"))
        assertFalse(repositorio.existe("S999"))
    }
}
