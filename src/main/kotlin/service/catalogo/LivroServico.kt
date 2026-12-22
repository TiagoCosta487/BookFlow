
package service.catalogo

import domain.catalogo.Livro
import repository.catalogo.AutorRepository
import repository.catalogo.GeneroLiterarioRepository
import repository.catalogo.LivroRepository

class LivroServico(
    private val livroRepository: LivroRepository = LivroRepository(),
    private val autorRepository: AutorRepository = AutorRepository(),
    private val generoRepository: GeneroLiterarioRepository =
        GeneroLiterarioRepository()
) {

    private val livros = livroRepository.carregarLivros().toMutableList()

    fun adicionarLivro(livro: Livro): Boolean {
        if (livros.any { it.livroId == livro.livroId }) {
            return false
        }

        if (!generoRepository.existe(livro.generoId)) {
            return false
        }

        if (livro.autorIds.any { !autorRepository.existe(it) }) {
            return false
        }

        livros.add(livro)
        livroRepository.guardarLivros(livros)

        return true
    }

    fun listarLivros(): List<Livro> {
        return livros.toList()
    }

    fun pesquisarPorTitulo(titulo: String): List<Livro> {
        return livros.filter {
            it.titulo.contains(titulo, ignoreCase = true)
        }
    }

    fun pesquisarPorISBN(isbn: String): Livro? {
        return livros.find { it.isbn == isbn }
    }

    fun desativarLivro(livroId: Long): Boolean {
        val livro = livros.find { it.livroId == livroId } ?: return false

        livro.desativar()
        livroRepository.guardarLivros(livros)

        return true
    }

    fun reativarLivro(livroId: Long): Boolean {
        val livro = livros.find { it.livroId == livroId } ?: return false

        livro.ativar()
        livroRepository.guardarLivros(livros)

        return true
    }
}
