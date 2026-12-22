
package repository

import domain.contas.Conta
import domain.contas.PerfilAcesso
import domain.contas.Sessao
import domain.emprestimos.Devolucao
import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import domain.emprestimos.Exemplar
import domain.pessoas.Leitor
import java.nio.file.Path
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.contas.ContaRepository
import repository.contas.SessaoRepository
import repository.pessoas.LeitorRepository
import repository.emprestimos.ExemplarRepository
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.DevolucaoRepository

class PersistenciaIntegracaoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    @Test
    fun dadosDevemPermanecerDisponiveisAposRecriarRepositorios() {
        val armazenamento = JsonFileStorage(diretorioTemporario)

        val contas = ContaRepository(armazenamento)
        val leitores = LeitorRepository(armazenamento)
        val exemplares = ExemplarRepository(armazenamento)
        val emprestimos = EmprestimoRepository(armazenamento)
        val devolucoes = DevolucaoRepository(armazenamento)
        val sessoes = SessaoRepository(armazenamento)

        val conta = Conta(
            contaId = 1,
            email = "leitor@bookflow.pt",
            passwordHash = "hash123",
            perfil = PerfilAcesso.LEITOR,
            dataCriacao = LocalDateTime.of(2026, 1, 1, 10, 0)
        )

        val leitor = Leitor(
            pessoaId = 10,
            nome = "Leitor de Teste",
            contaId = 1,
            dataRegisto = LocalDate.of(2026, 1, 1)
        )

        val exemplar = Exemplar(
            exemplarId = 20,
            livroId = 30,
            codigoBarras = "BAR020"
        )

        val emprestimo = Emprestimo(
            emprestimoId = 40,
            leitorId = 10,
            exemplarId = 20,
            dataEmprestimo = LocalDate.of(2026, 1, 2),
            dataPrevistaDevolucao = LocalDate.of(2026, 1, 16),
            estado = EstadoEmprestimo.CONCLUIDO
        )

        val devolucao = Devolucao(
            devolucaoId = 50,
            emprestimoId = 40,
            dataDevolucao = LocalDate.of(2026, 1, 15),
            observacoes = "Devolução de teste"
        )

        val sessao = Sessao(
            sessaoId = "SESSAO001",
            contaId = 1
        )

        contas.guardarContas(listOf(conta))
        leitores.guardarLeitores(listOf(leitor))
        exemplares.guardarExemplares(listOf(exemplar))
        emprestimos.guardarEmprestimos(listOf(emprestimo))
        devolucoes.guardarDevolucoes(listOf(devolucao))
        sessoes.guardarSessoes(listOf(sessao))

        // Simula a criação de novas instâncias após reiniciar a aplicação.

        val novasContas = ContaRepository(
            JsonFileStorage(diretorioTemporario)
        )
        val novosLeitores = LeitorRepository(
            JsonFileStorage(diretorioTemporario)
        )
        val novosExemplares = ExemplarRepository(
            JsonFileStorage(diretorioTemporario)
        )
        val novosEmprestimos = EmprestimoRepository(
            JsonFileStorage(diretorioTemporario)
        )
        val novasDevolucoes = DevolucaoRepository(
            JsonFileStorage(diretorioTemporario)
        )
        val novasSessoes = SessaoRepository(
            JsonFileStorage(diretorioTemporario)
        )

        val contaRecuperada = novasContas.pesquisarPorId(1)
        val leitorRecuperado = novosLeitores.pesquisarPorId(10)
        val exemplarRecuperado = novosExemplares.pesquisarPorId(20)
        val emprestimoRecuperado = novosEmprestimos.pesquisarPorId(40)
        val devolucaoRecuperada = novasDevolucoes.pesquisarPorId(50)
        val sessaoRecuperada = novasSessoes.pesquisarPorId("SESSAO001")

        assertNotNull(contaRecuperada)
        assertNotNull(leitorRecuperado)
        assertNotNull(exemplarRecuperado)
        assertNotNull(emprestimoRecuperado)
        assertNotNull(devolucaoRecuperada)
        assertNotNull(sessaoRecuperada)

        assertEquals(1L, leitorRecuperado.contaId)
        assertEquals(10L, emprestimoRecuperado.leitorId)
        assertEquals(20L, emprestimoRecuperado.exemplarId)
        assertEquals(40L, devolucaoRecuperada.emprestimoId)
        assertEquals(1L, sessaoRecuperada.contaId)

        assertEquals(
            EstadoEmprestimo.CONCLUIDO,
            emprestimoRecuperado.estado
        )

        assertTrue(exemplarRecuperado.ativo)
    }
}
