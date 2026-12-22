package service.contas

import domain.contas.Sessao
import repository.contas.ContaRepository
import repository.contas.SessaoRepository

class SessaoServico(
    private val sessaoRepository: SessaoRepository = SessaoRepository(),
    private val contaRepository: ContaRepository = ContaRepository()
) {

    private val sessoes = sessaoRepository.carregarSessoes().toMutableList()

    fun adicionarSessao(sessao: Sessao): Boolean {
        if (sessoes.any { it.sessaoId == sessao.sessaoId }) {
            return false
        }

        val conta = contaRepository.pesquisarPorId(sessao.contaId)
            ?: return false

        if (!conta.ativa) {
            return false
        }

        sessoes.add(sessao)
        sessaoRepository.guardarSessoes(sessoes)

        return true
    }

    fun listarSessoes(): List<Sessao> {
        return sessoes.toList()
    }

    fun pesquisarPorId(sessaoId: String): Sessao? {
        return sessoes.find { it.sessaoId == sessaoId }
    }

    fun listarPorConta(contaId: Long): List<Sessao> {
        return sessoes.filter { it.contaId == contaId }
    }

    fun listarSessoesAtivas(): List<Sessao> {
        return sessoes.filter { it.ativa }
    }

    fun terminarSessao(sessaoId: String): Boolean {
        val sessao = pesquisarPorId(sessaoId) ?: return false

        if (!sessao.ativa) {
            return false
        }

        sessao.terminar()
        sessaoRepository.guardarSessoes(sessoes)

        return true
    }
}