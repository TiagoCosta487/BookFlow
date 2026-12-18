
package service.pessoas

import domain.pessoas.Leitor
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class LeitorServicoTeste {

    private val servico = LeitorServico()

    private fun criarLeitor(
        id: Long = 1,
        nome: String = "Ana Silva"
    ) = Leitor(
        pessoaId = id,
        nome = nome,
        contaId = id,
        dataRegisto = LocalDate.of(2026, 1, 1)
    )

    @Test
    fun adicionarLeitorComSucesso() {
        assertTrue(servico.adicionarLeitor(criarLeitor()))
        assertEquals(1, servico.listarLeitores().size)
    }

    @Test
    fun rejeitarLeitorComIdDuplicado() {
        servico.adicionarLeitor(criarLeitor())

        assertFalse(servico.adicionarLeitor(criarLeitor()))
        assertEquals(1, servico.listarLeitores().size)
    }

    @Test
    fun listarLeitores() {
        servico.adicionarLeitor(criarLeitor())
        servico.adicionarLeitor(criarLeitor(2, "João Costa"))

        assertEquals(2, servico.listarLeitores().size)
    }

    @Test
    fun pesquisarLeitorPorId() {
        servico.adicionarLeitor(criarLeitor())

        assertEquals(1, servico.pesquisarPorId(1)?.pessoaId)
        assertNull(servico.pesquisarPorId(99))
    }

    @Test
    fun pesquisarLeitorPorNome() {
        servico.adicionarLeitor(criarLeitor())
        servico.adicionarLeitor(criarLeitor(2, "João Costa"))

        assertEquals(1, servico.pesquisarPorNome("ana").size)
    }

    @Test
    fun listarApenasLeitoresAtivos() {
        servico.adicionarLeitor(criarLeitor())
        servico.adicionarLeitor(criarLeitor(2, "João Costa"))
        servico.desativarLeitor(2)

        assertEquals(1, servico.listarLeitoresAtivos().size)
    }

    @Test
    fun desativarEReativarLeitor() {
        servico.adicionarLeitor(criarLeitor())

        assertTrue(servico.desativarLeitor(1))
        assertFalse(servico.pesquisarPorId(1)!!.ativo)

        assertTrue(servico.reativarLeitor(1))
        assertTrue(servico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun naoAlterarLeitorInexistente() {
        assertFalse(servico.desativarLeitor(99))
        assertFalse(servico.reativarLeitor(99))
    }
}
