
package service.emprestimos

import domain.catalogo.Livro
import domain.emprestimos.Exemplar
import kotlinx.serialization.builtins.ListSerializer
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.LivroRepository
import repository.emprestimos.ExemplarRepository
import java.nio.file.Path
import kotlin.test.*

class ExemplarServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var servico: ExemplarServico
    private lateinit var livroRepository: LivroRepository
    private lateinit var exemplarRepository: ExemplarRepository

    private val livro = Livro(
        livroId = 1L,
        titulo = "Livro de Teste",
        generoId = 1L,
        autorIds = listOf(1L)
    )

    @BeforeEach
    fun preparar() {
        val armazenamento = JsonFileStorage(diretorioTemporario)
        livroRepository = LivroRepository(armazenamento)
        exemplarRepository = ExemplarRepository(armazenamento)

        livroRepository.guardarLivros(listOf(livro))

        servico = ExemplarServico(
            exemplarRepository,
            livroRepository
        )
    }

    @Test
    fun testarAdicionarExemplar() {
        val exemplar = Exemplar(1L, 1L, "ABC001")

        assertTrue(servico.adicionarExemplar(exemplar))
        assertEquals(1, servico.listarExemplares().size)
    }

    @Test
    fun testarImpedirDuplicados() {
        val primeiro = Exemplar(1L, 1L, "ABC001")
        val duplicado = Exemplar(1L, 1L, "ABC002")
        val codigoDuplicado = Exemplar(2L, 1L, "ABC001")

        assertTrue(servico.adicionarExemplar(primeiro))
        assertFalse(servico.adicionarExemplar(duplicado))
        assertFalse(servico.adicionarExemplar(codigoDuplicado))
        assertEquals(1, servico.listarExemplares().size)
    }

    @Test
    fun testarListarPorLivro() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))
        servico.adicionarExemplar(Exemplar(2L, 1L, "ABC002"))

        assertEquals(2, servico.listarPorLivro(1L).size)
    }

    @Test
    fun testarListarDisponiveis() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))
        servico.adicionarExemplar(Exemplar(2L, 1L, "ABC002"))
        servico.emprestarExemplar(1L)

        assertEquals(1, servico.listarDisponiveis(1L).size)
    }

    @Test
    fun testarEmprestarExemplar() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))

        assertTrue(servico.emprestarExemplar(1L))
        assertFalse(servico.emprestarExemplar(1L))
    }

    @Test
    fun testarDisponibilizarExemplar() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))
        servico.emprestarExemplar(1L)

        assertTrue(servico.disponibilizarExemplar(1L))
    }

    @Test
    fun testarDesativarExemplar() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))

        assertTrue(servico.desativarExemplar(1L))
        assertFalse(servico.pesquisarPorId(1L)!!.ativo)
    }

    @Test
    fun testarPesquisarPorId() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))

        assertNotNull(servico.pesquisarPorId(1L))
        assertNull(servico.pesquisarPorId(99L))
    }

    @Test
    fun testarPersistencia() {
        servico.adicionarExemplar(Exemplar(1L, 1L, "ABC001"))

        val novoServico = ExemplarServico(
            exemplarRepository,
            livroRepository
        )

        assertEquals(1, novoServico.listarExemplares().size)
    }
}
