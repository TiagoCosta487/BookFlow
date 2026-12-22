
package service.emprestimos

import domain.emprestimos.Devolucao
import domain.emprestimos.EstadoEmprestimo
import domain.emprestimos.EstadoExemplar
import repository.emprestimos.DevolucaoRepository
import repository.emprestimos.EmprestimoRepository
import repository.emprestimos.ExemplarRepository

class DevolucaoServico(
    private val devolucaoRepository: DevolucaoRepository = DevolucaoRepository(),
    private val emprestimoRepository: EmprestimoRepository = EmprestimoRepository(),
    private val exemplarRepository: ExemplarRepository = ExemplarRepository()
) {

    private val devolucoes =
        devolucaoRepository.carregarDevolucoes().toMutableList()

    fun adicionarDevolucao(devolucao: Devolucao): Boolean {
        if (devolucoes.any {
                it.devolucaoId == devolucao.devolucaoId ||
                        it.emprestimoId == devolucao.emprestimoId
            }) return false

        val emprestimo = emprestimoRepository.pesquisarPorId(
            devolucao.emprestimoId
        ) ?: return false

        if (emprestimo.estado != EstadoEmprestimo.ATIVO &&
            emprestimo.estado != EstadoEmprestimo.EM_ATRASO
        ) return false

        val exemplares = exemplarRepository.carregarExemplares().toMutableList()
        val exemplar = exemplares.find {
            it.exemplarId == emprestimo.exemplarId
        } ?: return false

        if (!exemplar.ativo || exemplar.estado != EstadoExemplar.EMPRESTADO) {
            return false
        }

        try {
            emprestimo.concluir()
            exemplar.disponibilizar()
        } catch (_: IllegalArgumentException) {
            return false
        }

        val emprestimos = emprestimoRepository.carregarEmprestimos().toMutableList()
        val indiceEmprestimo = emprestimos.indexOfFirst {
            it.emprestimoId == emprestimo.emprestimoId
        }
        if (indiceEmprestimo == -1) return false

        emprestimos[indiceEmprestimo] = emprestimo
        exemplares[exemplares.indexOfFirst {
            it.exemplarId == exemplar.exemplarId
        }] = exemplar

        devolucoes.add(devolucao)

        emprestimoRepository.guardarEmprestimos(emprestimos)
        exemplarRepository.guardarExemplares(exemplares)
        guardar()

        return true
    }

    fun listarDevolucoes(): List<Devolucao> = devolucoes.toList()

    fun pesquisarPorId(devolucaoId: Long): Devolucao? =
        devolucoes.find { it.devolucaoId == devolucaoId }

    fun pesquisarPorEmprestimo(emprestimoId: Long): Devolucao? =
        devolucoes.find { it.emprestimoId == emprestimoId }

    fun removerDevolucao(devolucaoId: Long): Boolean {
        val devolucao = pesquisarPorId(devolucaoId) ?: return false
        devolucoes.remove(devolucao)
        guardar()
        return true
    }

    private fun guardar() {
        devolucaoRepository.guardarDevolucoes(devolucoes)
    }
}
