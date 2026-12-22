
package service.contas

import domain.contas.Conta
import repository.contas.ContaRepository

class ContaServico(
    private val contaRepository: ContaRepository = ContaRepository()
) {

    private val contas = contaRepository.carregarContas().toMutableList()

    fun adicionarConta(conta: Conta): Boolean {
        if (contas.any {
                it.contaId == conta.contaId ||
                        it.email.equals(conta.email, ignoreCase = true)
            }) {
            return false
        }

        contas.add(conta)
        contaRepository.guardarContas(contas)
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
        contaRepository.guardarContas(contas)

        return true
    }

    fun ativarConta(contaId: Long): Boolean {
        val conta = pesquisarPorId(contaId) ?: return false

        conta.ativar()
        contaRepository.guardarContas(contas)

        return true
    }
}
