package service.contas

import domain.contas.Conta
import domain.contas.PerfilAcesso
import domain.contas.Sessao
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.contas.ContaRepository
import repository.contas.SessaoRepository

class SessaoServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private val armazenamento
        get() = JsonFileStorage(diretorioTemporario)

    private fun criarServico(): SessaoServico {
        return SessaoServico(
            SessaoRepository(armazenamento),
            ContaRepository(armazenamento)
        )
    }

    private fun criarConta(
        id: Long = 10,
        ativa: Boolean = true
    ): Conta {
        val conta = Conta(
            contaId = id,
            email = "leitor$id@bookflow.pt",
            passwordHash = "hash123",
            perfil = PerfilAcesso.LEITOR
        )

        if (!ativa) conta.desativar()

        return conta
    }

    private fun criarSessao(
        id: String = "sessao-1",
        contaId: Long = 10
    ) = Sessao(id, contaId)

    @Test
    fun deveAdicionarSessaoDeContaExistente() {
        val contaRepository = ContaRepository(armazenamento)
        contaRepository.guardarContas(listOf(criarConta()))

        val servico = criarServico()

        assertTrue(servico.adicionarSessao(criarSessao()))
        assertEquals(1, servico.listarSessoes().size)
    }

    @Test
    fun naoDeveAdicionarSessaoDeContaInexistente() {
        val servico = criarServico()

        assertFalse(servico.adicionarSessao(criarSessao()))
    }

    @Test
    fun naoDeveAdicionarSessaoDeContaInativa() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta(ativa = false)))

        val servico = criarServico()

        assertFalse(servico.adicionarSessao(criarSessao()))
    }

    @Test
    fun naoDeveAdicionarSessoesComIdentificadoresRepetidos() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val servico = criarServico()

        assertTrue(servico.adicionarSessao(criarSessao()))
        assertFalse(servico.adicionarSessao(criarSessao()))
    }

    @Test
    fun devePesquisarSessaoPorIdentificador() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val servico = criarServico()
        servico.adicionarSessao(criarSessao())

        assertNotNull(servico.pesquisarPorId("sessao-1"))
        assertNull(servico.pesquisarPorId("inexistente"))
    }

    @Test
    fun deveListarSessoesPorConta() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta(10), criarConta(20)))

        val servico = criarServico()

        servico.adicionarSessao(criarSessao("sessao-1", 10))
        servico.adicionarSessao(criarSessao("sessao-2", 20))

        assertEquals(1, servico.listarPorConta(10).size)
    }

    @Test
    fun deveTerminarSessao() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val servico = criarServico()
        servico.adicionarSessao(criarSessao())

        assertTrue(servico.terminarSessao("sessao-1"))
        assertFalse(servico.pesquisarPorId("sessao-1")!!.ativa)
    }

    @Test
    fun naoDeveTerminarSessaoInexistente() {
        val servico = criarServico()

        assertFalse(servico.terminarSessao("inexistente"))
    }

    @Test
    fun naoDeveTerminarSessaoJaTerminada() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val servico = criarServico()

        val sessao = Sessao(
            sessaoId = "sessao-1",
            contaId = 10,
            fim = java.time.LocalDateTime.now().minusMinutes(5)
        )

        assertTrue(servico.adicionarSessao(sessao))
        assertFalse(servico.terminarSessao("sessao-1"))
    }

    @Test
    fun deveRecuperarSessoesAposRecriarServico() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val primeiroServico = criarServico()
        primeiroServico.adicionarSessao(criarSessao())

        val segundoServico = criarServico()

        assertEquals(1, segundoServico.listarSessoes().size)
        assertNotNull(segundoServico.pesquisarPorId("sessao-1"))
    }

    @Test
    fun devePersistirEncerramentoDaSessao() {
        ContaRepository(armazenamento)
            .guardarContas(listOf(criarConta()))

        val primeiroServico = criarServico()
        primeiroServico.adicionarSessao(criarSessao())
        primeiroServico.terminarSessao("sessao-1")

        val segundoServico = criarServico()

        assertFalse(segundoServico.pesquisarPorId("sessao-1")!!.ativa)
    }
}