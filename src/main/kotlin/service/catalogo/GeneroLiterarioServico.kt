
package service.catalogo

import domain.catalogo.GeneroLiterario
import repository.catalogo.GeneroLiterarioRepository
import repository.catalogo.LivroRepository

class GeneroLiterarioServico(
    private val generoRepository: GeneroLiterarioRepository =
        GeneroLiterarioRepository(),
    private val livroRepository: LivroRepository = LivroRepository()
) {

    private val generos =
        generoRepository.carregarGeneros().toMutableList()

    fun adicionarGenero(genero: GeneroLiterario): Boolean {
        if (generos.any { it.generoId == genero.generoId }) {
            return false
        }

        generos.add(genero)
        generoRepository.guardarGeneros(generos)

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
        val genero = generos.find {
            it.generoId == generoId
        } ?: return false

        val associadoAUmLivro = livroRepository.carregarLivros().any {
            it.generoId == generoId
        }

        if (associadoAUmLivro) {
            return false
        }

        generos.remove(genero)
        generoRepository.guardarGeneros(generos)

        return true
    }
}
