package repository.emprestimos

import domain.emprestimos.Devolucao
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class DevolucaoRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "devolucoes.json"

    fun guardarDevolucoes(devolucoes: List<Devolucao>) {
        armazenamento.guardar(
            nomeFicheiro,
            devolucoes,
            ListSerializer(Devolucao.serializer())
        )
    }

    fun carregarDevolucoes(): List<Devolucao> {
        return armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(Devolucao.serializer())
        ) ?: emptyList()
    }

    fun pesquisarPorId(devolucaoId: Long): Devolucao? {
        return carregarDevolucoes().find {
            it.devolucaoId == devolucaoId
        }
    }

    fun existe(devolucaoId: Long): Boolean {
        return pesquisarPorId(devolucaoId) != null
    }
}