
package service.emprestimos

import domain.emprestimos.Exemplar

class ExemplarServico {

    private val exemplares = mutableListOf<Exemplar>()

    fun adicionarExemplar(exemplar: Exemplar): Boolean {
        if (exemplares.any {
                it.exemplarId == exemplar.exemplarId ||
                        it.codigoBarras == exemplar.codigoBarras
            }) {
            return false
        }

        exemplares.add(exemplar)
        return true
    }

    fun listarExemplares(): List<Exemplar> {
        return exemplares.toList()
    }

    fun pesquisarPorId(exemplarId: Long): Exemplar? {
        return exemplares.find { it.exemplarId == exemplarId }
    }

    fun listarPorLivro(livroId: Long): List<Exemplar> {
        return exemplares.filter {
            it.livroId == livroId && it.ativo
        }
    }

    fun listarDisponiveis(livroId: Long): List<Exemplar> {
        return exemplares.filter {
            it.livroId == livroId &&
                    it.ativo &&
                    it.estado == domain.emprestimos.EstadoExemplar.DISPONIVEL
        }
    }

    fun emprestarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        return try {
            exemplar.emprestar()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    fun disponibilizarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        return try {
            exemplar.disponibilizar()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    fun marcarIndisponivel(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        exemplar.marcarIndisponivel()
        return true
    }

    fun desativarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        exemplar.desativar()
        return true
    }
}
