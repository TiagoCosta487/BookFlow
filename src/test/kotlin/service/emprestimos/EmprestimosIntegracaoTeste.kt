
package service.emprestimos

import domain.catalogo.Livro
import domain.emprestimos.Devolucao
import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import domain.emprestimos.EstadoExemplar
import domain.emprestimos.Exemplar
import domain.pessoas.Leitor
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.catalogo.LivroRepository
import repository.emprestimos.DevolucaoRepository
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.ExemplarRepository
import repository.pessoas.LeitorRepository
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class EmprestimosIntegracaoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var armazenamento: JsonFileStorage
    private lateinit var livroRepository: LivroRepository
    private lateinit var leitorRepository: LeitorRepository
    private lateinit var exemplarRepository: ExemplarRepository
    private lateinit var emprestimoRepository: EmprestimoRepository
    private lateinit var devolucaoRepository: DevolucaoRepository

    @BeforeEach
    fun preparar() {
        armazenamento = JsonFileStorage(diretorioTemporario)

        livroRepository = LivroRepository(armazenamento)
        leitorRepository = LeitorRepository(armazenamento)
        exemplarRepository = ExemplarRepository(armazenamento)
        emprestimoRepository = EmprestimoRepository(armazenamento)
        devolucaoRepository = DevolucaoRepository(armazenamento)

        livroRepository.guardarLivros(
            listOf(
                Livro(
                    livroId = 1L,
                    titulo = "Livro de Teste",
                    generoId = 1L,
                    autorIds = listOf(1L)
                )
            )
        )

        leitorRepository.guardarLeitores(
            listOf(
                Leitor(
                    pessoaId = 1L,
                    nome = "Leitor Teste",
                    contaId = 1L,
                    dataRegisto = LocalDate.now()
                )
            )
        )

        exemplarRepository.guardarExemplares(
            listOf(Exemplar(1L, 1L, "ABC001"))
        )
    }

    @Test
    fun `deve realizar emprestimo e devolucao com persistencia`() {
        val exemplarServico = ExemplarServico(
            exemplarRepository,
            livroRepository
        )

        val emprestimoServico = EmprestimoServico(
            emprestimoRepository,
            exemplarRepository,
            leitorRepository
        )

        val devolucaoServico = DevolucaoServico(
            devolucaoRepository,
            emprestimoRepository,
            exemplarRepository
        )

        val emprestimo = Emprestimo(
            emprestimoId = 1L,
            leitorId = 1L,
            exemplarId = 1L,
            dataEmprestimo = LocalDate.now()
        )

        assertTrue(emprestimoServico.adicionarEmprestimo(emprestimo))

        assertEquals(
            EstadoExemplar.EMPRESTADO,
            exemplarRepository.pesquisarPorId(1L)?.estado
        )

        assertTrue(
            devolucaoServico.adicionarDevolucao(
                Devolucao(
                    devolucaoId = 1L,
                    emprestimoId = 1L,
                    dataDevolucao = LocalDate.now()
                )
            )
        )

        assertEquals(
            EstadoEmprestimo.CONCLUIDO,
            emprestimoRepository.pesquisarPorId(1L)?.estado
        )

        assertEquals(
            EstadoExemplar.DISPONIVEL,
            exemplarRepository.pesquisarPorId(1L)?.estado
        )

        val novoEmprestimoServico = EmprestimoServico(
            emprestimoRepository,
            exemplarRepository,
            leitorRepository
        )

        assertNotNull(novoEmprestimoServico.pesquisarPorId(1L))
    }
}

