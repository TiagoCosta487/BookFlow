
package repository.contas

import domain.contas.Conta
import domain.contas.PerfilAcesso
import java.nio.file.Path
import java.time.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class ContaRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        ContaRepository(JsonFileStorage(diretorioTemporario))

    private fun criarConta(id: Long = 1) = Conta(
        contaId = id,
        email = "utilizador$id@bookflow.pt",
        passwordHash = "hash$id",
        perfil = PerfilAcesso.LEITOR,
        dataCriacao = LocalDateTime.of(2026, 1, 10, 12, 0)
    )

    @Test
    fun guardarECarregarContas() {
        val repositorio = criarRepositorio()
        val contaAtiva = criarConta(1)
        val contaInativa = criarConta(2)
        contaInativa.desativar()

        repositorio.guardarContas(listOf(contaAtiva, contaInativa))

        val carregadas = repositorio.carregarContas()

        assertEquals(2, carregadas.size)
        assertTrue(carregadas[0].ativa)
        assertFalse(carregadas[1].ativa)
        assertEquals(contaAtiva.email, carregadas[0].email)
        assertEquals(contaAtiva.dataCriacao, carregadas[0].dataCriacao)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarContas().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarConta() {
        val repositorio = criarRepositorio()
        repositorio.guardarContas(listOf(criarConta(1)))

        val resultado = repositorio.pesquisarPorId(1)

        assertEquals("utilizador1@bookflow.pt", resultado?.email)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()
        repositorio.guardarContas(listOf(criarConta(1)))

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeContaEstaGuardada() {
        val repositorio = criarRepositorio()
        repositorio.guardarContas(listOf(criarConta(1)))

        assertTrue(repositorio.existe(1))
        assertFalse(repositorio.existe(99))
    }
}
