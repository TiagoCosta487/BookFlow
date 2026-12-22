
package service.emprestimos

import domain.emprestimos.Devolucao
import domain.emprestimos.Emprestimo
import domain.emprestimos.Exemplar
import domain.pessoas.Leitor
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.emprestimos.DevolucaoRepository
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.ExemplarRepository
import repository.pessoas.LeitorRepository
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.*

class DevolucaoServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var servico: DevolucaoServico
    private lateinit var devolucaoRepository: DevolucaoRepository
    private lateinit var emprestimoRepository: EmprestimoRepository
    private lateinit var exemplarRepository: ExemplarRepository

    @BeforeEach
    fun preparar() {
        val armazenamento = JsonFileStorage(diretorioTemporario)

        devolucaoRepository = DevolucaoRepository(armazenamento)
        emprestimoRepository = EmprestimoRepository(armazenamento)
        exemplarRepository = ExemplarRepository(armazenamento)

        val leitorRepository = LeitorRepository(armazenamento)
        leitorRepository.guardarLeitores(
            listOf(Leitor(
                pessoaId = 1L,
                nome = "Leitor Teste",
                contaId = 1L,
                dataRegisto = LocalDate.now()
            ))
        )

        exemplarRepository.guardarExemplares(
            listOf(Exemplar(1L, 1L, "ABC001", domain.emprestimos.EstadoExemplar.EMPRESTADO))
        )

        emprestimoRepository.guardarEmprestimos(
            listOf(Emprestimo(1L, 1L, 1L, LocalDate.now()))
        )

        servico = DevolucaoServico(
            devolucaoRepository,
            emprestimoRepository,
            exemplarRepository
        )
    }

    private fun criarDevolucao(
        id: Long = 1L,
        emprestimoId: Long = 1L
    ) = Devolucao(
        devolucaoId = id,
        emprestimoId = emprestimoId,
        dataDevolucao = LocalDate.now()
    )

    @Test
    fun `deve adicionar devolucao`() {
        assertTrue(servico.adicionarDevolucao(criarDevolucao()))
        assertEquals(1, servico.listarDevolucoes().size)
    }

    @Test
    fun `deve listar devolucoes`() {
        servico.adicionarDevolucao(criarDevolucao())

        assertEquals(1, servico.listarDevolucoes().size)
    }

    @Test
    fun `deve pesquisar devolucao por identificador`() {
        servico.adicionarDevolucao(criarDevolucao())

        assertNotNull(servico.pesquisarPorId(1L))
        assertNull(servico.pesquisarPorId(99L))
    }

    @Test
    fun `deve pesquisar devolucao por emprestimo`() {
        servico.adicionarDevolucao(criarDevolucao())

        assertNotNull(servico.pesquisarPorEmprestimo(1L))
    }

    @Test
    fun `deve impedir devolucoes duplicadas`() {
        assertTrue(servico.adicionarDevolucao(criarDevolucao()))
        assertFalse(
            servico.adicionarDevolucao(
                criarDevolucao(id = 2L)
            )
        )
    }

    @Test
    fun `deve remover devolucao`() {
        servico.adicionarDevolucao(criarDevolucao())

        assertTrue(servico.removerDevolucao(1L))
        assertNull(servico.pesquisarPorId(1L))
    }

    @Test
    fun `deve concluir emprestimo e disponibilizar exemplar`() {
        assertTrue(servico.adicionarDevolucao(criarDevolucao()))

        assertEquals(
            domain.emprestimos.EstadoEmprestimo.CONCLUIDO,
            emprestimoRepository.pesquisarPorId(1L)!!.estado
        )

        assertEquals(
            domain.emprestimos.EstadoExemplar.DISPONIVEL,
            exemplarRepository.pesquisarPorId(1L)!!.estado
        )
    }

    @Test
    fun `deve persistir devolucoes`() {
        servico.adicionarDevolucao(criarDevolucao())

        val novoServico = DevolucaoServico(
            devolucaoRepository,
            emprestimoRepository,
            exemplarRepository
        )

        assertEquals(1, novoServico.listarDevolucoes().size)
    }
}
