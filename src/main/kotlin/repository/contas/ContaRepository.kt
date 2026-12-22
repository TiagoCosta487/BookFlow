package repository.contas

import domain.contas.Conta
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class ContaRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "contas.json"

    fun guardarContas(contas: List<Conta>) {
        val dados = contas.map { conta ->
            ContaDados(
                contaId = conta.contaId,
                email = conta.email,
                passwordHash = conta.passwordHash,
                perfil = conta.perfil,
                ativa = conta.ativa,
                dataCriacao = conta.dataCriacao
            )
        }

        armazenamento.guardar(
            nomeFicheiro,
            dados,
            ListSerializer(ContaDados.serializer())
        )
    }

    fun carregarContas(): List<Conta> {
        val dados = armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(ContaDados.serializer())
        ) ?: return emptyList()

        return dados.map { dado ->
            val conta = Conta(
                contaId = dado.contaId,
                email = dado.email,
                passwordHash = dado.passwordHash,
                perfil = dado.perfil,
                dataCriacao = dado.dataCriacao
            )

            if (!dado.ativa) {
                conta.desativar()
            }

            conta
        }
    }

    fun pesquisarPorId(contaId: Long): Conta? {
        return carregarContas().find {
            it.contaId == contaId
        }
    }

    fun existe(contaId: Long): Boolean {
        return pesquisarPorId(contaId) != null
    }
}