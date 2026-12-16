
package domain.catalogo

import kotlinx.serialization.Serializable

@Serializable
class Livro(
    val livroId: Long,
    val titulo: String,
    val isbn: String? = null,
    val anoPublicacao: Int? = null,
    val sinopse: String? = null,
    val generoId: Long,
    val autorIds: List<Long>,
    var ativo: Boolean = true
) {
    fun desativar() {
        ativo = false
    }

    fun ativar() {
        ativo = true
    }
}


