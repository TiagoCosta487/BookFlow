package repository

import domain.catalogo.Autor
import kotlinx.serialization.builtins.ListSerializer

class AutorRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "autores.json"

    fun guardarAutores(autores: List<Autor>) {
        armazenamento.guardar(
            nomeFicheiro,
            autores,
            ListSerializer(Autor.serializer())
        )
    }

    fun carregarAutores(): List<Autor> {
        return armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(Autor.serializer())
        ) ?: emptyList()
    }

    fun pesquisarPorId(autorId: Long): Autor? {
        return carregarAutores().find {
            it.autorId == autorId
        }
    }

    fun existe(autorId: Long): Boolean {
        return pesquisarPorId(autorId) != null
    }
}