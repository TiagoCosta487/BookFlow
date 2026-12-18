
package service.pessoas

import domain.pessoas.Bibliotecario
import domain.pessoas.Funcionario
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FuncionarioServicoTeste {

    private val servico = FuncionarioServico()

    private fun criarFuncionario(
        id: Long = 1,
        codigo: String = "FUNC001",
        nome: String = "João Silva"
    ): Funcionario = Bibliotecario(
        pessoaId = id,
        nome = nome,
        contaId = id,
        codigoFuncionario = codigo,
        dataAdmissao = LocalDate.of(2025, 1, 1)
    )

    @Test
    fun adicionarFuncionarioComSucesso() {
        assertTrue(servico.adicionarFuncionario(criarFuncionario()))
        assertEquals(1, servico.listarFuncionarios().size)
    }

    @Test
    fun rejeitarFuncionarioComIdDuplicado() {
        servico.adicionarFuncionario(criarFuncionario())

        assertFalse(servico.adicionarFuncionario(criarFuncionario(
            codigo = "FUNC002"
        )))
    }

    @Test
    fun rejeitarFuncionarioComCodigoDuplicado() {
        servico.adicionarFuncionario(criarFuncionario())

        assertFalse(servico.adicionarFuncionario(criarFuncionario(
            id = 2
        )))
    }

    @Test
    fun listarFuncionarios() {
        servico.adicionarFuncionario(criarFuncionario())
        servico.adicionarFuncionario(
            criarFuncionario(2, "FUNC002", "Maria Costa")
        )

        assertEquals(2, servico.listarFuncionarios().size)
    }

    @Test
    fun pesquisarFuncionarioPorId() {
        servico.adicionarFuncionario(criarFuncionario())

        assertEquals(1, servico.pesquisarPorId(1)?.pessoaId)
        assertNull(servico.pesquisarPorId(99))
    }

    @Test
    fun pesquisarFuncionarioPorCodigo() {
        servico.adicionarFuncionario(criarFuncionario())

        assertEquals(
            "FUNC001",
            servico.pesquisarPorCodigo("FUNC001")?.codigoFuncionario
        )
        assertNull(servico.pesquisarPorCodigo("FUNC999"))
    }

    @Test
    fun pesquisarFuncionarioPorNome() {
        servico.adicionarFuncionario(criarFuncionario())

        assertEquals(1, servico.pesquisarPorNome("joão").size)
    }

    @Test
    fun listarApenasFuncionariosAtivos() {
        servico.adicionarFuncionario(criarFuncionario())
        servico.adicionarFuncionario(
            criarFuncionario(2, "FUNC002", "Maria Costa")
        )
        servico.desativarFuncionario(2)

        assertEquals(1, servico.listarFuncionariosAtivos().size)
    }

    @Test
    fun desativarEReativarFuncionario() {
        servico.adicionarFuncionario(criarFuncionario())

        assertTrue(servico.desativarFuncionario(1))
        assertFalse(servico.pesquisarPorId(1)!!.ativo)

        assertTrue(servico.reativarFuncionario(1))
        assertTrue(servico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun naoAlterarFuncionarioInexistente() {
        assertFalse(servico.desativarFuncionario(99))
        assertFalse(servico.reativarFuncionario(99))
    }
}
