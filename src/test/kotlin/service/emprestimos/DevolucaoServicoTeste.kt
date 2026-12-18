
package service.emprestimos

import domain.emprestimos.Devolucao
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DevolucaoServicoTeste {

    private fun criarDevolucao(
        id: Long = 1,
        emprestimoId: Long = 10
    ) = Devolucao(
        devolucaoId = id,
        emprestimoId = emprestimoId,
        dataDevolucao = LocalDate.of(2026, 12, 18)
    )

    @Test
    fun `deve adicionar devolucao`() {
        val servico = DevolucaoServico()

        assertTrue(servico.adicionarDevolucao(criarDevolucao()))
        assertEquals(1, servico.listarDevolucoes().size)
    }

    @Test
    fun `nao deve adicionar devolucoes com identificadores repetidos`() {
        val servico = DevolucaoServico()

        servico.adicionarDevolucao(criarDevolucao())

        assertFalse(servico.adicionarDevolucao(criarDevolucao()))
    }

    @Test
    fun `nao deve registar duas devolucoes para o mesmo emprestimo`() {
        val servico = DevolucaoServico()

        servico.adicionarDevolucao(criarDevolucao(id = 1, emprestimoId = 10))

        assertFalse(
            servico.adicionarDevolucao(
                criarDevolucao(id = 2, emprestimoId = 10)
            )
        )
    }

    @Test
    fun `deve listar devolucoes`() {
        val servico = DevolucaoServico()

        servico.adicionarDevolucao(criarDevolucao(id = 1))
        servico.adicionarDevolucao(criarDevolucao(id = 2, emprestimoId = 20))

        assertEquals(2, servico.listarDevolucoes().size)
    }

    @Test
    fun `deve pesquisar devolucao por identificador`() {
        val servico = DevolucaoServico()
        servico.adicionarDevolucao(criarDevolucao())

        assertNotNull(servico.pesquisarPorId(1))
        assertNull(servico.pesquisarPorId(99))
    }

    @Test
    fun `deve pesquisar devolucao por emprestimo`() {
        val servico = DevolucaoServico()
        servico.adicionarDevolucao(criarDevolucao())

        assertNotNull(servico.pesquisarPorEmprestimo(10))
        assertNull(servico.pesquisarPorEmprestimo(99))
    }

    @Test
    fun `deve remover devolucao`() {
        val servico = DevolucaoServico()
        servico.adicionarDevolucao(criarDevolucao())

        assertTrue(servico.removerDevolucao(1))
        assertTrue(servico.listarDevolucoes().isEmpty())
    }

    @Test
    fun `nao deve remover devolucao inexistente`() {
        val servico = DevolucaoServico()

        assertFalse(servico.removerDevolucao(99))
    }
}
