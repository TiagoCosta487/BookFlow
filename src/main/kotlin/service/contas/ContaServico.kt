
package service.contas

import domain.contas.Conta

class ContaServico {

    private val contas = mutableListOf<Conta>()

    fun adicionarConta(conta: Conta): Boolean {
        if (contas.any {
                it.contaId == conta.contaId ||
                        it.email.equals(conta.email, ignoreCase = true)
            }) {
            return false
        }

        contas.add(conta)
        return true
    }

    fun listarContas(): List<Conta> {
        return contas.toList()
    }

    fun pesquisarPorId(contaId: Long): Conta? {
        return contas.find { it.contaId == contaId }
    }

    fun pesquisarPorEmail(email: String): Conta? {
        return contas.find {
            it.email.equals(email, ignoreCase = true)
        }
    }

    fun autenticar(email: String, passwordHash: String): Conta? {
        val conta = pesquisarPorEmail(email) ?: return null

        if (!conta.ativa || conta.passwordHash != passwordHash) {
            return null
        }

        return conta
    }

    fun desativarConta(contaId: Long): Boolean {
        val conta = pesquisarPorId(contaId) ?: return false
        conta.desativar()
        return true
    }

    fun ativarConta(contaId: Long): Boolean {
        val conta = pesquisarPorId(contaId) ?: return false
        conta.ativar()
        return true
    }
}
