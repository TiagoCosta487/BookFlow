
package service.contas

import domain.contas.Sessao

class SessaoServico {

    private val sessoes = mutableListOf<Sessao>()

    fun adicionarSessao(sessao: Sessao): Boolean {
        if (sessoes.any {
                it.sessaoId == sessao.sessaoId
            }) {
            return false
        }

        sessoes.add(sessao)
        return true
    }

    fun listarSessoes(): List<Sessao> {
        return sessoes.toList()
    }

    fun pesquisarPorId(sessaoId: String): Sessao? {
        return sessoes.find {
            it.sessaoId == sessaoId
        }
    }

    fun listarPorConta(contaId: Long): List<Sessao> {
        return sessoes.filter {
            it.contaId == contaId
        }
    }

    fun listarSessoesAtivas(): List<Sessao> {
        return sessoes.filter {
            it.ativa
        }
    }

    fun terminarSessao(sessaoId: String): Boolean {
        val sessao = pesquisarPorId(sessaoId) ?: return false

        if (!sessao.ativa) {
            return false
        }

        sessao.terminar()
        return true
    }
}
