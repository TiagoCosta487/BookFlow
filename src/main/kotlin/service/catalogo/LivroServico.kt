package service.catalogo



import domain.catalogo.Livro

class LivroServico {

    private val livros = mutableListOf<Livro>()

    fun adicionarLivro(livro: Livro): Boolean {
        if (livros.any { it.livroId == livro.livroId }) {
            return false
        }

        livros.add(livro)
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
        return true
    }

    fun reativarLivro(livroId: Long): Boolean {
        val livro = livros.find { it.livroId == livroId } ?: return false

        livro.ativar()
        return true
    }
}
