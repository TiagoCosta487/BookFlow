
package service.catalogo

import domain.catalogo.Livro
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue

class LivroServicoTeste {

    private lateinit var livroServico: LivroServico

    @BeforeEach
    fun preparar() {
        livroServico = LivroServico()
    }

    private fun criarLivro(
        id: Long = 1L,
        titulo: String = "Os Maias",
        isbn: String = "9789720041234"
    ): Livro {
        return Livro(
            livroId = id,
            titulo = titulo,
            isbn = isbn,
            anoPublicacao = 1888,
            sinopse = "Uma obra de Eça de Queirós.",
            generoId = 1L,
            autorIds = listOf(1L)
        )
    }

    @Test
    fun testarAdicionarLivro() {
        val resultado = livroServico.adicionarLivro(criarLivro())

        assertTrue(resultado)
        assertEquals(1, livroServico.listarLivros().size)
    }

    @Test
    fun testarImpedirIdentificadoresDuplicados() {
        livroServico.adicionarLivro(criarLivro())

        val resultado = livroServico.adicionarLivro(
            criarLivro(titulo = "Outro livro")
        )

        assertFalse(resultado)
        assertEquals(1, livroServico.listarLivros().size)
    }

    @Test
    fun testarListarLivros() {
        livroServico.adicionarLivro(criarLivro())
        livroServico.adicionarLivro(
            criarLivro(id = 2L, titulo = "Mensagem")
        )

        assertEquals(2, livroServico.listarLivros().size)
    }

    @Test
    fun testarPesquisarPorTitulo() {
        livroServico.adicionarLivro(criarLivro())
        livroServico.adicionarLivro(
            criarLivro(id = 2L, titulo = "Mensagem")
        )

        val resultado = livroServico.pesquisarPorTitulo("maias")

        assertEquals(1, resultado.size)
        assertEquals("Os Maias", resultado[0].titulo)
    }

    @Test
    fun testarPesquisarPorISBN() {
        livroServico.adicionarLivro(criarLivro())

        val resultado = livroServico.pesquisarPorISBN("9789720041234")

        assertNotNull(resultado)
        assertEquals("Os Maias", resultado?.titulo)
    }

    @Test
    fun testarDesativarEReativarLivro() {
        val livro = criarLivro()
        livroServico.adicionarLivro(livro)

        assertTrue(livroServico.desativarLivro(1L))
        assertFalse(livro.ativo)

        assertTrue(livroServico.reativarLivro(1L))
        assertTrue(livro.ativo)
    }
}
