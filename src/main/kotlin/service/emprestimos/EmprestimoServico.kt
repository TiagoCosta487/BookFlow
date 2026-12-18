
package service.emprestimos

import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import java.time.LocalDate

class EmprestimoServico {

    private val emprestimos = mutableListOf<Emprestimo>()

    fun adicionarEmprestimo(emprestimo: Emprestimo): Boolean {
        if (emprestimos.any {
                it.emprestimoId == emprestimo.emprestimoId
            }) {
            return false
        }

        emprestimos.add(emprestimo)
        return true
    }

    fun listarEmprestimos(): List<Emprestimo> {
        return emprestimos.toList()
    }

    fun pesquisarPorId(emprestimoId: Long): Emprestimo? {
        return emprestimos.find {
            it.emprestimoId == emprestimoId
        }
    }

    fun listarPorLeitor(leitorId: Long): List<Emprestimo> {
        return emprestimos.filter {
            it.leitorId == leitorId
        }
    }

    fun listarPorExemplar(exemplarId: Long): List<Emprestimo> {
        return emprestimos.filter {
            it.exemplarId == exemplarId
        }
    }

    fun listarEmprestimosAtivos(): List<Emprestimo> {
        return emprestimos.filter {
            it.estado == EstadoEmprestimo.ATIVO ||
                    it.estado == EstadoEmprestimo.EM_ATRASO
        }
    }

    fun verificarAtrasos(dataAtual: LocalDate = LocalDate.now()) {
        emprestimos.forEach {
            it.verificarAtraso(dataAtual)
        }
    }

    fun concluirEmprestimo(emprestimoId: Long): Boolean {
        val emprestimo = pesquisarPorId(emprestimoId) ?: return false

        return try {
            emprestimo.concluir()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }
}
