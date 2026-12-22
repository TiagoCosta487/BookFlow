
package service.catalogo

import domain.catalogo.Autor
import domain.catalogo.GeneroLiterario
import domain.catalogo.Livro
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.AutorRepository
import repository.catalogo.GeneroLiterarioRepository
import repository.catalogo.LivroRepository
import java.nio.file.Path

class LivroServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var armazenamento: JsonFileStorage
    private lateinit var livroRepositorio: LivroRepository
    private lateinit var autorRepositorio: AutorRepository
    private lateinit var generoRepositorio: GeneroLiterarioRepository
    private lateinit var livroServico: LivroServico

    @BeforeEach
    fun preparar() {
        armazenamento = JsonFileStorage(diretorioTemporario)

        livroRepositorio = LivroRepository(armazenamento)
        autorRepositorio = AutorRepository(armazenamento)
        generoRepositorio = GeneroLiterarioRepository(armazenamento)

        autorRepositorio.guardarAutores(
            listOf(Autor(1L, "Eça de Queirós", "Portuguesa"))
        )

        generoRepositorio.guardarGeneros(
            listOf(GeneroLiterario(1L, "Romance"))
        )

        livroServico = LivroServico(
            livroRepositorio,
            autorRepositorio,
            generoRepositorio
        )
    }

    private fun criarLivro(
        id: Long = 1L,
        titulo: String = "Os Maias",
        isbn: String = "9789720041234",
        generoId: Long = 1L,
        autorIds: List<Long> = listOf(1L)
    ): Livro {
        return Livro(
            livroId = id,
            titulo = titulo,
            isbn = isbn,
            anoPublicacao = 1888,
            sinopse = "Uma obra de Eça de Queirós.",
            generoId = generoId,
            autorIds = autorIds
        )
    }

    @Test
    fun testarAdicionarLivro() {
        assertTrue(livroServico.adicionarLivro(criarLivro()))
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

    @Test
    fun testarRecuperarLivrosAposRecriarServico() {
        livroServico.adicionarLivro(criarLivro())

        val novoServico = LivroServico(
            livroRepositorio,
            autorRepositorio,
            generoRepositorio
        )

        assertEquals(1, novoServico.listarLivros().size)
        assertEquals("Os Maias", novoServico.listarLivros()[0].titulo)
    }

    @Test
    fun testarGuardarEstadoDeAtivacao() {
        livroServico.adicionarLivro(criarLivro())
        livroServico.desativarLivro(1L)

        val novoServico = LivroServico(
            livroRepositorio,
            autorRepositorio,
            generoRepositorio
        )

        assertFalse(novoServico.listarLivros()[0].ativo)
    }

    @Test
    fun testarImpedirLivroComGeneroInexistente() {
        val resultado = livroServico.adicionarLivro(
            criarLivro(generoId = 99L)
        )

        assertFalse(resultado)
        assertTrue(livroServico.listarLivros().isEmpty())
    }

    @Test
    fun testarImpedirLivroComAutorInexistente() {
        val resultado = livroServico.adicionarLivro(
            criarLivro(autorIds = listOf(99L))
        )

        assertFalse(resultado)
        assertTrue(livroServico.listarLivros().isEmpty())
    }

    @Test
    fun testarImpedirLivroComUmDosAutoresInexistente() {
        val resultado = livroServico.adicionarLivro(
            criarLivro(autorIds = listOf(1L, 99L))
        )

        assertFalse(resultado)
        assertTrue(livroServico.listarLivros().isEmpty())
    }
}
