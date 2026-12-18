
package service.pessoas

import domain.pessoas.Leitor

class LeitorServico {

    private val leitores = mutableListOf<Leitor>()

    fun adicionarLeitor(leitor: Leitor): Boolean {
        if (leitores.any { it.pessoaId == leitor.pessoaId }) {
            return false
        }

        leitores.add(leitor)
        return true
    }

    fun listarLeitores(): List<Leitor> {
        return leitores.toList()
    }

    fun pesquisarPorId(pessoaId: Long): Leitor? {
        return leitores.find { it.pessoaId == pessoaId }
    }

    fun pesquisarPorNome(nome: String): List<Leitor> {
        return leitores.filter {
            it.nome.contains(nome, ignoreCase = true)
        }
    }

    fun listarLeitoresAtivos(): List<Leitor> {
        return leitores.filter { it.ativo }
    }

    fun desativarLeitor(pessoaId: Long): Boolean {
        val leitor = pesquisarPorId(pessoaId) ?: return false
        leitor.desativar()
        return true
    }

    fun reativarLeitor(pessoaId: Long): Boolean {
        val leitor = pesquisarPorId(pessoaId) ?: return false
        leitor.ativar()
        return true
    }
}
