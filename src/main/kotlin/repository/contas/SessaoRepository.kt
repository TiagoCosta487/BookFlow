package repository.contas

import domain.contas.Sessao
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class SessaoRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "sessoes.json"

    fun guardarSessoes(sessoes: List<Sessao>) {
        val dados = sessoes.map { sessao ->
            SessaoDados(
                sessaoId = sessao.sessaoId,
                contaId = sessao.contaId,
                inicio = sessao.inicio,
                fim = sessao.fim
            )
        }

        armazenamento.guardar(
            nomeFicheiro,
            dados,
            ListSerializer(SessaoDados.serializer())
        )
    }

    fun carregarSessoes(): List<Sessao> {
        val dados = armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(SessaoDados.serializer())
        ) ?: return emptyList()

        return dados.map { dado ->
            Sessao(
                sessaoId = dado.sessaoId,
                contaId = dado.contaId,
                inicio = dado.inicio,
                fim = dado.fim
            )
        }
    }

    fun pesquisarPorId(sessaoId: String): Sessao? {
        return carregarSessoes().find {
            it.sessaoId == sessaoId
        }
    }

    fun existe(sessaoId: String): Boolean {
        return pesquisarPorId(sessaoId) != null
    }
}