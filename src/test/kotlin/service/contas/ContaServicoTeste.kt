package service.contas

import domain.contas.Conta
import domain.contas.PerfilAcesso
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.contas.ContaRepository

class ContaServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarServico() =
        ContaServico(
            ContaRepository(JsonFileStorage(diretorioTemporario))
        )

    private fun criarConta(
        id: Long = 1,
        email: String = "leitor@bookflow.pt",
        passwordHash: String = "hash123"
    ) = Conta(
        contaId = id,
        email = email,
        passwordHash = passwordHash,
        perfil = PerfilAcesso.LEITOR
    )

    @Test
    fun `deve adicionar conta`() {
        val servico = criarServico()

        assertTrue(servico.adicionarConta(criarConta()))
        assertEquals(1, servico.listarContas().size)
    }

    @Test
    fun `nao deve adicionar contas com identificadores repetidos`() {
        val servico = criarServico()

        servico.adicionarConta(criarConta())

        assertFalse(servico.adicionarConta(criarConta()))
    }

    @Test
    fun `nao deve adicionar contas com emails repetidos`() {
        val servico = criarServico()

        servico.adicionarConta(criarConta())

        assertFalse(
            servico.adicionarConta(
                criarConta(id = 2, email = "LEITOR@BOOKFLOW.PT")
            )
        )
    }

    @Test
    fun `deve pesquisar conta por email`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())

        assertNotNull(servico.pesquisarPorEmail("LEITOR@BOOKFLOW.PT"))
        assertNull(servico.pesquisarPorEmail("inexistente@bookflow.pt"))
    }

    @Test
    fun `deve pesquisar conta por identificador`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())

        assertNotNull(servico.pesquisarPorId(1))
        assertNull(servico.pesquisarPorId(99))
    }

    @Test
    fun `deve autenticar conta com credenciais corretas`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())

        assertNotNull(servico.autenticar("leitor@bookflow.pt", "hash123"))
    }

    @Test
    fun `nao deve autenticar conta com hash incorreto`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())

        assertNull(servico.autenticar("leitor@bookflow.pt", "hasherrado"))
    }

    @Test
    fun `nao deve autenticar conta desativada`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())
        servico.desativarConta(1)

        assertNull(servico.autenticar("leitor@bookflow.pt", "hash123"))
    }

    @Test
    fun `deve ativar e desativar conta`() {
        val servico = criarServico()
        servico.adicionarConta(criarConta())

        assertTrue(servico.desativarConta(1))
        assertFalse(servico.pesquisarPorId(1)!!.ativa)

        assertTrue(servico.ativarConta(1))
        assertTrue(servico.pesquisarPorId(1)!!.ativa)
    }
}