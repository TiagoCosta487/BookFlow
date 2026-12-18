
package service.emprestimos

import domain.emprestimos.Exemplar
import domain.emprestimos.EstadoExemplar
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class ExemplarServicoTeste {

    private lateinit var exemplarServico: ExemplarServico

    @BeforeEach
    fun preparar() {
        exemplarServico = ExemplarServico()
    }

    private fun criarExemplar(
        id: Long = 1L,
        livroId: Long = 1L,
        codigoBarras: String = "EX001",
        estado: EstadoExemplar = EstadoExemplar.DISPONIVEL,
        ativo: Boolean = true
    ): Exemplar {
        return Exemplar(
            exemplarId = id,
            livroId = livroId,
            codigoBarras = codigoBarras,
            estado = estado,
            ativo = ativo
        )
    }

    @Test
    fun testarAdicionarExemplar() {
        val resultado = exemplarServico.adicionarExemplar(criarExemplar())

        assertTrue(resultado)
        assertEquals(1, exemplarServico.listarExemplares().size)
    }

    @Test
    fun testarImpedirDuplicados() {
        exemplarServico.adicionarExemplar(criarExemplar())

        val resultado = exemplarServico.adicionarExemplar(
            criarExemplar(id = 2L, codigoBarras = "EX001")
        )

        assertFalse(resultado)
        assertEquals(1, exemplarServico.listarExemplares().size)
    }

    @Test
    fun testarListarPorLivro() {
        exemplarServico.adicionarExemplar(criarExemplar())
        exemplarServico.adicionarExemplar(
            criarExemplar(id = 2L, livroId = 1L, codigoBarras = "EX002")
        )
        exemplarServico.adicionarExemplar(
            criarExemplar(id = 3L, livroId = 2L, codigoBarras = "EX003")
        )

        assertEquals(2, exemplarServico.listarPorLivro(1L).size)
    }

    @Test
    fun testarListarDisponiveis() {
        exemplarServico.adicionarExemplar(criarExemplar())
        exemplarServico.adicionarExemplar(
            criarExemplar(
                id = 2L,
                codigoBarras = "EX002",
                estado = EstadoExemplar.EMPRESTADO
            )
        )

        assertEquals(1, exemplarServico.listarDisponiveis(1L).size)
    }

    @Test
    fun testarEmprestarExemplar() {
        exemplarServico.adicionarExemplar(criarExemplar())

        val resultado = exemplarServico.emprestarExemplar(1L)

        assertTrue(resultado)
        assertEquals(
            EstadoExemplar.EMPRESTADO,
            exemplarServico.pesquisarPorId(1L)?.estado
        )
    }

    @Test
    fun testarImpedirEmprestimoDeExemplarIndisponivel() {
        exemplarServico.adicionarExemplar(
            criarExemplar(estado = EstadoExemplar.INDISPONIVEL)
        )

        val resultado = exemplarServico.emprestarExemplar(1L)

        assertFalse(resultado)
    }

    @Test
    fun testarDisponibilizarExemplar() {
        exemplarServico.adicionarExemplar(
            criarExemplar(estado = EstadoExemplar.EMPRESTADO)
        )

        val resultado = exemplarServico.disponibilizarExemplar(1L)

        assertTrue(resultado)
        assertEquals(
            EstadoExemplar.DISPONIVEL,
            exemplarServico.pesquisarPorId(1L)?.estado
        )
    }

    @Test
    fun testarDesativarExemplar() {
        exemplarServico.adicionarExemplar(criarExemplar())

        val resultado = exemplarServico.desativarExemplar(1L)

        assertTrue(resultado)
        assertFalse(exemplarServico.pesquisarPorId(1L)?.ativo ?: true)
    }
}
