
package service.catalogo

import domain.catalogo.GeneroLiterario
import domain.catalogo.Livro
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.GeneroLiterarioRepository
import repository.catalogo.LivroRepository
import java.nio.file.Path

class GeneroLiterarioServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var armazenamento: JsonFileStorage
    private lateinit var generoRepositorio: GeneroLiterarioRepository
    private lateinit var livroRepositorio: LivroRepository
    private lateinit var generoServico: GeneroLiterarioServico

    @BeforeEach
    fun preparar() {
        armazenamento = JsonFileStorage(diretorioTemporario)

        generoRepositorio = GeneroLiterarioRepository(armazenamento)
        livroRepositorio = LivroRepository(armazenamento)

        generoServico = GeneroLiterarioServico(
            generoRepositorio,
            livroRepositorio
        )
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
    fun testarAdicionarGenero() {
        assertTrue(generoServico.adicionarGenero(criarGenero()))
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

        assertTrue(generoServico.removerGenero(1L))
        assertEquals(0, generoServico.listarGeneros().size)
    }

    @Test
    fun testarRecuperarGenerosAposRecriarServico() {
        generoServico.adicionarGenero(criarGenero())

        val novoServico = GeneroLiterarioServico(
            generoRepositorio,
            livroRepositorio
        )

        assertEquals(1, novoServico.listarGeneros().size)
        assertEquals("Romance", novoServico.listarGeneros()[0].nome)
    }

    @Test
    fun testarGuardarRemocaoDeGenero() {
        generoServico.adicionarGenero(criarGenero())
        generoServico.removerGenero(1L)

        val novoServico = GeneroLiterarioServico(
            generoRepositorio,
            livroRepositorio
        )

        assertEquals(0, novoServico.listarGeneros().size)
    }

    @Test
    fun testarImpedirRemocaoDeGeneroAssociadoAUmLivro() {
        generoServico.adicionarGenero(criarGenero())
        criarLivroAssociado()

        assertFalse(generoServico.removerGenero(1L))
        assertNotNull(generoServico.pesquisarPorId(1L))
    }
}
