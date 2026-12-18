
package service.emprestimos

import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class EmprestimoServicoTeste {

    private fun criarEmprestimo(
        id: Long = 1,
        leitorId: Long = 10,
        exemplarId: Long = 100
    ) = Emprestimo(
        emprestimoId = id,
        leitorId = leitorId,
        exemplarId = exemplarId,
        dataEmprestimo = LocalDate.of(2026, 12, 1)
    )

    @Test
    fun `deve adicionar emprestimo`() {
        val servico = EmprestimoServico()

        assertTrue(servico.adicionarEmprestimo(criarEmprestimo()))
        assertEquals(1, servico.listarEmprestimos().size)
    }

    @Test
    fun `nao deve adicionar emprestimos com identificadores repetidos`() {
        val servico = EmprestimoServico()

        servico.adicionarEmprestimo(criarEmprestimo())

        assertFalse(servico.adicionarEmprestimo(criarEmprestimo()))
    }

    @Test
    fun `deve listar emprestimos por leitor`() {
        val servico = EmprestimoServico()

        servico.adicionarEmprestimo(criarEmprestimo(id = 1, leitorId = 10))
        servico.adicionarEmprestimo(criarEmprestimo(id = 2, leitorId = 20))

        assertEquals(1, servico.listarPorLeitor(10).size)
    }

    @Test
    fun `deve pesquisar emprestimo por identificador`() {
        val servico = EmprestimoServico()
        servico.adicionarEmprestimo(criarEmprestimo())

        assertNotNull(servico.pesquisarPorId(1))
        assertNull(servico.pesquisarPorId(99))
    }

    @Test
    fun `deve listar emprestimos ativos`() {
        val servico = EmprestimoServico()

        servico.adicionarEmprestimo(criarEmprestimo(id = 1))
        servico.adicionarEmprestimo(criarEmprestimo(id = 2))

        assertEquals(2, servico.listarEmprestimosAtivos().size)
    }

    @Test
    fun `deve identificar emprestimos em atraso`() {
        val servico = EmprestimoServico()
        val emprestimo = criarEmprestimo()

        servico.adicionarEmprestimo(emprestimo)
        servico.verificarAtrasos(LocalDate.of(2026, 12, 20))

        assertEquals(EstadoEmprestimo.EM_ATRASO, emprestimo.estado)
    }

    @Test
    fun `deve concluir emprestimo`() {
        val servico = EmprestimoServico()
        val emprestimo = criarEmprestimo()

        servico.adicionarEmprestimo(emprestimo)

        assertTrue(servico.concluirEmprestimo(1))
        assertEquals(EstadoEmprestimo.CONCLUIDO, emprestimo.estado)
    }

    @Test
    fun `nao deve concluir emprestimo inexistente`() {
        val servico = EmprestimoServico()

        assertFalse(servico.concluirEmprestimo(99))
    }
}
