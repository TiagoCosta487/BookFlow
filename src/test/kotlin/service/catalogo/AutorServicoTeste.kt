
package service.catalogo

import domain.catalogo.Autor
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class AutorServicoTeste {

    private lateinit var autorServico: AutorServico

    @BeforeEach
    fun preparar() {
        autorServico = AutorServico()
    }

    private fun criarAutor(
        id: Long = 1L,
        nome: String = "Eça de Queirós"
    ): Autor {
        return Autor(
            autorId = id,
            nome = nome,
            nacionalidade = "Portuguesa"
        )
    }

    @Test
    fun testarAdicionarAutor() {
        val resultado = autorServico.adicionarAutor(criarAutor())

        assertTrue(resultado)
        assertEquals(1, autorServico.listarAutores().size)
    }

    @Test
    fun testarImpedirIdentificadoresDuplicados() {
        autorServico.adicionarAutor(criarAutor())

        val resultado = autorServico.adicionarAutor(
            criarAutor(nome = "Outro Autor")
        )

        assertFalse(resultado)
        assertEquals(1, autorServico.listarAutores().size)
    }

    @Test
    fun testarListarAutores() {
        autorServico.adicionarAutor(criarAutor())
        autorServico.adicionarAutor(
            criarAutor(id = 2L, nome = "Fernando Pessoa")
        )

        assertEquals(2, autorServico.listarAutores().size)
    }

    @Test
    fun testarPesquisarPorNome() {
        autorServico.adicionarAutor(criarAutor())
        autorServico.adicionarAutor(
            criarAutor(id = 2L, nome = "Fernando Pessoa")
        )

        val resultado = autorServico.pesquisarPorNome("Eça")

        assertEquals(1, resultado.size)
        assertEquals("Eça de Queirós", resultado[0].nome)
    }

    @Test
    fun testarPesquisarPorId() {
        autorServico.adicionarAutor(criarAutor())

        val resultado = autorServico.pesquisarPorId(1L)

        assertNotNull(resultado)
        assertEquals("Eça de Queirós", resultado?.nome)
    }

    @Test
    fun testarRemoverAutor() {
        autorServico.adicionarAutor(criarAutor())

        val resultado = autorServico.removerAutor(1L)

        assertTrue(resultado)
        assertEquals(0, autorServico.listarAutores().size)
    }
}
