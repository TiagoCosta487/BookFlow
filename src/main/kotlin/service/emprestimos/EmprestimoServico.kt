
package service.emprestimos

import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import domain.emprestimos.EstadoExemplar
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.ExemplarRepository
import repository.pessoas.LeitorRepository
import java.time.LocalDate

class EmprestimoServico(
    private val emprestimoRepository: EmprestimoRepository = EmprestimoRepository(),
    private val exemplarRepository: ExemplarRepository = ExemplarRepository(),
    private val leitorRepository: LeitorRepository = LeitorRepository()
) {

    private val emprestimos =
        emprestimoRepository.carregarEmprestimos().toMutableList()

    fun adicionarEmprestimo(emprestimo: Emprestimo): Boolean {
        if (emprestimos.any {
                it.emprestimoId == emprestimo.emprestimoId
            }) return false

        if (!leitorRepository.existe(emprestimo.leitorId)) return false

        val exemplar = exemplarRepository.pesquisarPorId(emprestimo.exemplarId)
            ?: return false

        if (!exemplar.ativo || exemplar.estado != EstadoExemplar.DISPONIVEL) {
            return false
        }

        val emprestimosAtivosDoLeitor = emprestimos.count {
            it.leitorId == emprestimo.leitorId &&
                    (it.estado == EstadoEmprestimo.ATIVO ||
                            it.estado == EstadoEmprestimo.EM_ATRASO)
        }

        if (emprestimosAtivosDoLeitor >= 5) return false

        exemplar.emprestar()
        exemplarRepository.guardarExemplares(
            exemplarRepository.carregarExemplares().map {
                if (it.exemplarId == exemplar.exemplarId) exemplar else it
            }
        )

        emprestimos.add(emprestimo)
        guardar()
        return true
    }

    fun listarEmprestimos(): List<Emprestimo> = emprestimos.toList()

    fun pesquisarPorId(emprestimoId: Long): Emprestimo? =
        emprestimos.find { it.emprestimoId == emprestimoId }

    fun listarPorLeitor(leitorId: Long): List<Emprestimo> =
        emprestimos.filter { it.leitorId == leitorId }

    fun listarPorExemplar(exemplarId: Long): List<Emprestimo> =
        emprestimos.filter { it.exemplarId == exemplarId }

    fun listarEmprestimosAtivos(): List<Emprestimo> =
        emprestimos.filter {
            it.estado == EstadoEmprestimo.ATIVO ||
                    it.estado == EstadoEmprestimo.EM_ATRASO
        }

    fun verificarAtrasos(dataAtual: LocalDate = LocalDate.now()) {
        emprestimos.forEach {
            it.verificarAtraso(dataAtual)
        }
        guardar()
    }

    fun concluirEmprestimo(emprestimoId: Long): Boolean {
        val emprestimo = pesquisarPorId(emprestimoId) ?: return false

        return try {
            emprestimo.concluir()
            guardar()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    private fun guardar() {
        emprestimoRepository.guardarEmprestimos(emprestimos)
    }
}
