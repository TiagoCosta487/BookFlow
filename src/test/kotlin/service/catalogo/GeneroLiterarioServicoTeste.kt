
package service.catalogo

import domain.catalogo.GeneroLiterario
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class GeneroLiterarioServicoTeste {

    private lateinit var generoServico: GeneroLiterarioServico

    @BeforeEach
    fun preparar() {
        generoServico = GeneroLiterarioServico()
    }

    private fun criarGenero(
        id: Long = 1L,
        nome: String = "Romance"
    ): GeneroLiterario {
        return GeneroLiterario(
            generoId = id,
            nome = nome,
            descricao = "Género literário de exemplo."
        )
    }

    @Test
    fun testarAdicionarGenero() {
        val resultado = generoServico.adicionarGenero(criarGenero())

        assertTrue(resultado)
        assertEquals(1, generoServico.listarGeneros().size)
    }

    @Test
    fun testarImpedirIdentificadoresDuplicados() {
        generoServico.adicionarGenero(criarGenero())

        val resultado = generoServico.adicionarGenero(
            criarGenero(nome = "Fantasia")
        )

        assertFalse(resultado)
        assertEquals(1, generoServico.listarGeneros().size)
    }

    @Test
    fun testarListarGeneros() {
        generoServico.adicionarGenero(criarGenero())
        generoServico.adicionarGenero(
            criarGenero(id = 2L, nome = "Fantasia")
        )

        assertEquals(2, generoServico.listarGeneros().size)
    }

    @Test
    fun testarPesquisarPorNome() {
        generoServico.adicionarGenero(criarGenero())
        generoServico.adicionarGenero(
            criarGenero(id = 2L, nome = "Fantasia")
        )

        val resultado = generoServico.pesquisarPorNome("roman")

        assertEquals(1, resultado.size)
        assertEquals("Romance", resultado[0].nome)
    }

    @Test
    fun testarPesquisarPorId() {
        generoServico.adicionarGenero(criarGenero())

        val resultado = generoServico.pesquisarPorId(1L)

        assertNotNull(resultado)
        assertEquals("Romance", resultado?.nome)
    }

    @Test
    fun testarRemoverGenero() {
        generoServico.adicionarGenero(criarGenero())

        val resultado = generoServico.removerGenero(1L)

        assertTrue(resultado)
        assertEquals(0, generoServico.listarGeneros().size)
    }
}
