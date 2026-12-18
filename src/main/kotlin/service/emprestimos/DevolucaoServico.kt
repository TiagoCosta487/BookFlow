
package service.emprestimos

import domain.emprestimos.Devolucao

class DevolucaoServico {

    private val devolucoes = mutableListOf<Devolucao>()

    fun adicionarDevolucao(devolucao: Devolucao): Boolean {
        if (devolucoes.any {
                it.devolucaoId == devolucao.devolucaoId ||
                        it.emprestimoId == devolucao.emprestimoId
            }) {
            return false
        }

        devolucoes.add(devolucao)
        return true
    }

    fun listarDevolucoes(): List<Devolucao> {
        return devolucoes.toList()
    }

    fun pesquisarPorId(devolucaoId: Long): Devolucao? {
        return devolucoes.find {
            it.devolucaoId == devolucaoId
        }
    }

    fun pesquisarPorEmprestimo(emprestimoId: Long): Devolucao? {
        return devolucoes.find {
            it.emprestimoId == emprestimoId
        }
    }

    fun removerDevolucao(devolucaoId: Long): Boolean {
        val devolucao = pesquisarPorId(devolucaoId) ?: return false

        devolucoes.remove(devolucao)
        return true
    }
}
