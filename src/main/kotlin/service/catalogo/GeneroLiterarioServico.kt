
package service.catalogo

import domain.catalogo.GeneroLiterario

class GeneroLiterarioServico {

    private val generos = mutableListOf<GeneroLiterario>()

    fun adicionarGenero(genero: GeneroLiterario): Boolean {
        if (generos.any { it.generoId == genero.generoId }) {
            return false
        }

        generos.add(genero)
        return true
    }

    fun listarGeneros(): List<GeneroLiterario> {
        return generos.toList()
    }

    fun pesquisarPorNome(nome: String): List<GeneroLiterario> {
        return generos.filter {
            it.nome.contains(nome, ignoreCase = true)
        }
    }

    fun pesquisarPorId(generoId: Long): GeneroLiterario? {
        return generos.find { it.generoId == generoId }
    }

    fun removerGenero(generoId: Long): Boolean {
        val genero = generos.find { it.generoId == generoId } ?: return false

        generos.remove(genero)
        return true
    }
}
