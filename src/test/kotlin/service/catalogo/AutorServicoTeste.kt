
package service.catalogo

import domain.catalogo.Autor
import domain.catalogo.Livro
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.AutorRepository
import repository.catalogo.LivroRepository
import java.nio.file.Path

class AutorServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var armazenamento: JsonFileStorage
    private lateinit var autorRepositorio: AutorRepository
    private lateinit var livroRepositorio: LivroRepository
    private lateinit var autorServico: AutorServico

    @BeforeEach
    fun preparar() {
        armazenamento = JsonFileStorage(diretorioTemporario)

        autorRepositorio = AutorRepository(armazenamento)
        livroRepositorio = LivroRepository(armazenamento)

        autorServico = AutorServico(
            autorRepositorio,
            livroRepositorio
        )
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

    private fun criarLivroAssociado() {
        livroRepositorio.guardarLivros(
            listOf(
                Livro(
                    livroId = 1L,
                    titulo = "Os Maias",
                    generoId = 1L,
                    autorIds = listOf(1L)
                )
            )
        )
    }

    @Test
    fun testarAdicionarAutor() {
        assertTrue(autorServico.adicionarAutor(criarAutor()))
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

        assertTrue(autorServico.removerAutor(1L))
        assertEquals(0, autorServico.listarAutores().size)
    }

    @Test
    fun testarRecuperarAutoresAposRecriarServico() {
        autorServico.adicionarAutor(criarAutor())

        val novoServico = AutorServico(
            autorRepositorio,
            livroRepositorio
        )

        assertEquals(1, novoServico.listarAutores().size)
        assertEquals("Eça de Queirós", novoServico.listarAutores()[0].nome)
    }

    @Test
    fun testarGuardarRemocaoDeAutor() {
        autorServico.adicionarAutor(criarAutor())
        autorServico.removerAutor(1L)

        val novoServico = AutorServico(
            autorRepositorio,
            livroRepositorio
        )

        assertEquals(0, novoServico.listarAutores().size)
    }

    @Test
    fun testarImpedirRemocaoDeAutorAssociadoAUmLivro() {
        autorServico.adicionarAutor(criarAutor())
        criarLivroAssociado()

        assertFalse(autorServico.removerAutor(1L))
        assertNotNull(autorServico.pesquisarPorId(1L))
    }
}
