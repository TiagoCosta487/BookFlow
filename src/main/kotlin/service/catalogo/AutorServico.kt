
package service.catalogo

import domain.catalogo.Autor
import repository.catalogo.AutorRepository
import repository.catalogo.LivroRepository

class AutorServico(
    private val autorRepository: AutorRepository = AutorRepository(),
    private val livroRepository: LivroRepository = LivroRepository()
) {

    private val autores = autorRepository.carregarAutores().toMutableList()

    fun adicionarAutor(autor: Autor): Boolean {
        if (autores.any { it.autorId == autor.autorId }) {
            return false
        }

        autores.add(autor)
        autorRepository.guardarAutores(autores)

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

        val associadoAUmLivro = livroRepository.carregarLivros().any {
            autorId in it.autorIds
        }

        if (associadoAUmLivro) {
            return false
        }

        autores.remove(autor)
        autorRepository.guardarAutores(autores)

        return true
    }
}
