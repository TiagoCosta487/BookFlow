package repository.catalogo

import domain.catalogo.GeneroLiterario
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class GeneroLiterarioRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "generos.json"

    fun guardarGeneros(generos: List<GeneroLiterario>) {
        armazenamento.guardar(
            nomeFicheiro,
            generos,
            ListSerializer(GeneroLiterario.serializer())
        )
    }

    fun carregarGeneros(): List<GeneroLiterario> {
        return armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(GeneroLiterario.serializer())
        ) ?: emptyList()
    }

    fun pesquisarPorId(generoId: Long): GeneroLiterario? {
        return carregarGeneros().find {
            it.generoId == generoId
        }
    }

    fun existe(generoId: Long): Boolean {
        return pesquisarPorId(generoId) != null
    }
}