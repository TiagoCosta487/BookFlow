
package service.contas

import domain.contas.Sessao
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SessaoServicoTeste {

    private fun criarSessao(
        id: String = "sessao-1",
        contaId: Long = 10
    ) = Sessao(
        sessaoId = id,
        contaId = contaId
    )

    @Test
    fun `deve adicionar sessao`() {
        val servico = SessaoServico()

        assertTrue(servico.adicionarSessao(criarSessao()))
        assertEquals(1, servico.listarSessoes().size)
    }

    @Test
    fun `nao deve adicionar sessoes com identificadores repetidos`() {
        val servico = SessaoServico()

        servico.adicionarSessao(criarSessao())

        assertFalse(servico.adicionarSessao(criarSessao()))
    }

    @Test
    fun `deve pesquisar sessao por identificador`() {
        val servico = SessaoServico()
        servico.adicionarSessao(criarSessao())

        assertNotNull(servico.pesquisarPorId("sessao-1"))
        assertNull(servico.pesquisarPorId("inexistente"))
    }

    @Test
    fun `deve listar sessoes por conta`() {
        val servico = SessaoServico()

        servico.adicionarSessao(criarSessao("sessao-1", 10))
        servico.adicionarSessao(criarSessao("sessao-2", 20))

        assertEquals(1, servico.listarPorConta(10).size)
    }

    @Test
    fun `deve listar sessoes ativas`() {
        val servico = SessaoServico()

        servico.adicionarSessao(criarSessao("sessao-1"))
        servico.adicionarSessao(criarSessao("sessao-2"))

        assertEquals(2, servico.listarSessoesAtivas().size)
    }

    @Test
    fun `deve terminar sessao`() {
        val servico = SessaoServico()
        servico.adicionarSessao(criarSessao())

        assertTrue(servico.terminarSessao("sessao-1"))
        assertFalse(servico.pesquisarPorId("sessao-1")!!.ativa)
    }

    @Test
    fun `nao deve terminar sessao inexistente`() {
        val servico = SessaoServico()

        assertFalse(servico.terminarSessao("inexistente"))
    }

    @Test
    fun `nao deve terminar uma sessao ja terminada`() {
        val servico = SessaoServico()
        val sessao = Sessao(
            sessaoId = "sessao-1",
            contaId = 10,
            fim = java.time.LocalDateTime.now().minusMinutes(5)
        )

        servico.adicionarSessao(sessao)

        assertFalse(servico.terminarSessao("sessao-1"))
    }
}
