package service.contas

import domain.contas.Conta
import domain.contas.PerfilAcesso
import domain.contas.Sessao
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.contas.ContaRepository
import repository.contas.SessaoRepository

class ContasSessoesIntegracaoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarArmazenamento() =
        JsonFileStorage(diretorioTemporario)

    @Test
    fun deveIntegrarContasSessoesEPersistencia() {
        val armazenamento = criarArmazenamento()

        val contaServico = ContaServico(
            ContaRepository(armazenamento)
        )

        val sessaoServico = SessaoServico(
            SessaoRepository(armazenamento),
            ContaRepository(armazenamento)
        )

        val conta = Conta(
            contaId = 1,
            email = "leitor@bookflow.pt",
            passwordHash = "hash123",
            perfil = PerfilAcesso.LEITOR
        )

        assertTrue(contaServico.adicionarConta(conta))
        assertTrue(
            sessaoServico.adicionarSessao(
                Sessao("sessao-1", 1)
            )
        )

        assertEquals(1, contaServico.listarContas().size)
        assertEquals(1, sessaoServico.listarSessoesAtivas().size)

        assertTrue(sessaoServico.terminarSessao("sessao-1"))

        val novoContaServico = ContaServico(
            ContaRepository(criarArmazenamento())
        )

        val novaSessaoServico = SessaoServico(
            SessaoRepository(criarArmazenamento()),
            ContaRepository(criarArmazenamento())
        )

        assertNotNull(novoContaServico.pesquisarPorId(1))
        assertNotNull(novaSessaoServico.pesquisarPorId("sessao-1"))
        assertFalse(
            novaSessaoServico.pesquisarPorId("sessao-1")!!.ativa
        )
    }

    @Test
    fun naoDeveCriarSessoesParaContasDesativadas() {
        val armazenamento = criarArmazenamento()

        val contaServico = ContaServico(
            ContaRepository(armazenamento)
        )

        val conta = Conta(
            contaId = 1,
            email = "leitor@bookflow.pt",
            passwordHash = "hash123",
            perfil = PerfilAcesso.LEITOR
        )

        assertTrue(contaServico.adicionarConta(conta))
        assertTrue(contaServico.desativarConta(1))

        val sessaoServico = SessaoServico(
            SessaoRepository(armazenamento),
            ContaRepository(armazenamento)
        )

        assertFalse(
            sessaoServico.adicionarSessao(
                Sessao("sessao-1", 1)
            )
        )
    }
}