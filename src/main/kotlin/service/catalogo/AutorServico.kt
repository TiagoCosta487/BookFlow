
package service.catalogo

import domain.catalogo.Autor

class AutorServico {

    private val autores = mutableListOf<Autor>()

    fun adicionarAutor(autor: Autor): Boolean {
        if (autores.any { it.autorId == autor.autorId }) {
            return false
        }

        autores.add(autor)
        return true
    }

    fun listarAutores(): List<Autor> {
        return autores.toList()
    }

    fun pesquisarPorNome(nome: String): List<Autor> {
        return autores.filter {
            it.nome.contains(nome, ignoreCase = true)
        }
    }

    fun pesquisarPorId(autorId: Long): Autor? {
        return autores.find { it.autorId == autorId }
    }

    fun removerAutor(autorId: Long): Boolean {
        val autor = autores.find { it.autorId == autorId } ?: return false

        autores.remove(autor)
        return true
    }
}
