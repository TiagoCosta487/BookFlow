package repository.catalogo

import domain.catalogo.Livro
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class LivroRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "livros.json"

    fun guardarLivros(livros: List<Livro>) {
        armazenamento.guardar(
            nomeFicheiro,
            livros,
            ListSerializer(Livro.serializer())
        )
    }

    fun carregarLivros(): List<Livro> {
        return armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(Livro.serializer())
        ) ?: emptyList()
    }

    fun pesquisarPorId(livroId: Long): Livro? {
        return carregarLivros().find {
            it.livroId == livroId
        }
    }

    fun existe(livroId: Long): Boolean {
        return pesquisarPorId(livroId) != null
    }
}