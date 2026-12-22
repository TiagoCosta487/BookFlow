
package service.emprestimos

import domain.emprestimos.Emprestimo
import domain.emprestimos.Exemplar
import domain.pessoas.Leitor
import kotlinx.serialization.builtins.ListSerializer
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.ExemplarRepository
import repository.pessoas.LeitorRepository
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.*

class EmprestimoServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var servico: EmprestimoServico
    private lateinit var armazenamento: JsonFileStorage
    private lateinit var emprestimoRepository: EmprestimoRepository
    private lateinit var exemplarRepository: ExemplarRepository
    private lateinit var leitorRepository: LeitorRepository

    @BeforeEach
    fun preparar() {
        armazenamento = JsonFileStorage(diretorioTemporario)
        emprestimoRepository = EmprestimoRepository(armazenamento)
        exemplarRepository = ExemplarRepository(armazenamento)
        leitorRepository = LeitorRepository(armazenamento)

        leitorRepository.guardarLeitores(
            listOf(Leitor(
                pessoaId = 1L,
                nome = "Leitor Teste",
                contaId = 1L,
                dataRegisto = LocalDate.now()
            ))
        )

        exemplarRepository.guardarExemplares(
            listOf(Exemplar(1L, 1L, "ABC001"))
        )

        servico = EmprestimoServico(
            emprestimoRepository,
            exemplarRepository,
            leitorRepository
        )
    }

    private fun criarEmprestimo(
        id: Long = 1L,
        leitorId: Long = 1L,
        exemplarId: Long = 1L,
        data: LocalDate = LocalDate.now()
    ) = Emprestimo(
        emprestimoId = id,
        leitorId = leitorId,
        exemplarId = exemplarId,
        dataEmprestimo = data
    )

    @Test
    fun `deve adicionar emprestimo`() {
        assertTrue(servico.adicionarEmprestimo(criarEmprestimo()))
        assertEquals(1, servico.listarEmprestimos().size)
    }

    @Test
    fun `deve listar emprestimos por leitor`() {
        assertTrue(servico.adicionarEmprestimo(criarEmprestimo()))
        assertEquals(1, servico.listarPorLeitor(1L).size)
    }

    @Test
    fun `deve pesquisar emprestimo por identificador`() {
        servico.adicionarEmprestimo(criarEmprestimo())

        assertNotNull(servico.pesquisarPorId(1L))
        assertNull(servico.pesquisarPorId(99L))
    }

    @Test
    fun `deve listar emprestimos ativos`() {
        servico.adicionarEmprestimo(criarEmprestimo())

        assertEquals(1, servico.listarEmprestimosAtivos().size)
    }

    @Test
    fun `deve identificar emprestimos em atraso`() {
        servico.adicionarEmprestimo(
            criarEmprestimo(data = LocalDate.now().minusDays(20))
        )

        servico.verificarAtrasos()

        assertEquals(
            domain.emprestimos.EstadoEmprestimo.EM_ATRASO,
            servico.pesquisarPorId(1L)!!.estado
        )
    }

    @Test
    fun `deve concluir emprestimo`() {
        servico.adicionarEmprestimo(criarEmprestimo())

        assertTrue(servico.concluirEmprestimo(1L))
        assertEquals(
            domain.emprestimos.EstadoEmprestimo.CONCLUIDO,
            servico.pesquisarPorId(1L)!!.estado
        )
    }

    @Test
    fun `nao deve aceitar emprestimo sem leitor`() {
        assertFalse(
            servico.adicionarEmprestimo(
                criarEmprestimo(leitorId = 99L)
            )
        )
    }

    @Test
    fun `nao deve aceitar emprestimo sem exemplar disponivel`() {
        assertTrue(servico.adicionarEmprestimo(criarEmprestimo()))
        assertFalse(
            servico.adicionarEmprestimo(
                criarEmprestimo(id = 2L)
            )
        )
    }

    @Test
    fun `deve persistir emprestimos`() {
        servico.adicionarEmprestimo(criarEmprestimo())

        val novoServico = EmprestimoServico(
            emprestimoRepository,
            exemplarRepository,
            leitorRepository
        )

        assertEquals(1, novoServico.listarEmprestimos().size)
    }
}
