package repository.pessoas

import domain.pessoas.Leitor
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class LeitorRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "leitores.json"

    fun guardarLeitores(leitores: List<Leitor>) {
        armazenamento.guardar(
            nomeFicheiro,
            leitores,
            ListSerializer(Leitor.serializer())
        )
    }

    fun carregarLeitores(): List<Leitor> {
        return armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(Leitor.serializer())
        ) ?: emptyList()
    }

    fun pesquisarPorId(pessoaId: Long): Leitor? {
        return carregarLeitores().find {
            it.pessoaId == pessoaId
        }
    }

    fun existe(pessoaId: Long): Boolean {
        return pesquisarPorId(pessoaId) != null
    }
}


