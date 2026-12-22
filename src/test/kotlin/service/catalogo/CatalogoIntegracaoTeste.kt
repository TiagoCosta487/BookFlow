
package service.catalogo

import domain.catalogo.Autor
import domain.catalogo.GeneroLiterario
import domain.catalogo.Livro
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.AutorRepository
import repository.catalogo.GeneroLiterarioRepository
import repository.catalogo.LivroRepository
import java.nio.file.Path

class CatalogoIntegracaoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    @Test
    fun testarIntegracaoCompletaDoCatalogo() {
        // Preparar armazenamento e repositórios partilhados.
        val armazenamento = JsonFileStorage(diretorioTemporario)

        val autorRepositorio = AutorRepository(armazenamento)
        val generoRepositorio = GeneroLiterarioRepository(armazenamento)
        val livroRepositorio = LivroRepository(armazenamento)

        // Criar os serviços.
        val autorServico = AutorServico(
            autorRepositorio,
            livroRepositorio
        )

        val generoServico = GeneroLiterarioServico(
            generoRepositorio,
            livroRepositorio
        )

        val livroServico = LivroServico(
            livroRepositorio,
            autorRepositorio,
            generoRepositorio
        )

        // Adicionar autor e género.
        assertTrue(
            autorServico.adicionarAutor(
                Autor(1L, "Eça de Queirós", "Portuguesa")
            )
        )

        assertTrue(
            generoServico.adicionarGenero(
                GeneroLiterario(1L, "Romance")
            )
        )

        // Adicionar livro associado ao autor e ao género.
        val livro = Livro(
            livroId = 1L,
            titulo = "Os Maias",
            isbn = "9789720041234",
            anoPublicacao = 1888,
            sinopse = "Uma obra de Eça de Queirós.",
            generoId = 1L,
            autorIds = listOf(1L)
        )

        assertTrue(livroServico.adicionarLivro(livro))
        assertEquals(1, livroServico.listarLivros().size)

        // Confirmar que as referências impedem as remoções.
        assertFalse(autorServico.removerAutor(1L))
        assertFalse(generoServico.removerGenero(1L))

        // Recriar os serviços para simular o reinício da aplicação.
        val novoAutorServico = AutorServico(
            autorRepositorio,
            livroRepositorio
        )

        val novoGeneroServico = GeneroLiterarioServico(
            generoRepositorio,
            livroRepositorio
        )

        val novoLivroServico = LivroServico(
            livroRepositorio,
            autorRepositorio,
            generoRepositorio
        )

        // Confirmar recuperação dos dados.
        assertEquals(1, novoAutorServico.listarAutores().size)
        assertEquals(1, novoGeneroServico.listarGeneros().size)
        assertEquals(1, novoLivroServico.listarLivros().size)

        // Confirmar que as associações continuam corretas.
        val livroRecuperado = novoLivroServico.listarLivros()[0]

        assertEquals(1L, livroRecuperado.generoId)
        assertTrue(1L in livroRecuperado.autorIds)

        assertNotNull(novoAutorServico.pesquisarPorId(1L))
        assertNotNull(novoGeneroServico.pesquisarPorId(1L))
    }
}
