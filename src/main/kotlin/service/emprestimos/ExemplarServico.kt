
package service.emprestimos

import domain.emprestimos.Exemplar
import domain.emprestimos.EstadoExemplar
import repository.JsonFileStorage
import repository.catalogo.LivroRepository
import repository.emprestimos.ExemplarRepository

class ExemplarServico(
    private val exemplarRepository: ExemplarRepository = ExemplarRepository(),
    private val livroRepository: LivroRepository = LivroRepository()
) {

    private val exemplares = exemplarRepository.carregarExemplares().toMutableList()

    fun adicionarExemplar(exemplar: Exemplar): Boolean {
        if (exemplares.any {
                it.exemplarId == exemplar.exemplarId ||
                        it.codigoBarras == exemplar.codigoBarras
            }) return false

        if (!livroRepository.existe(exemplar.livroId)) return false

        exemplares.add(exemplar)
        guardar()
        return true
    }

    fun listarExemplares(): List<Exemplar> = exemplares.toList()

    fun pesquisarPorId(exemplarId: Long): Exemplar? =
        exemplares.find { it.exemplarId == exemplarId }

    fun listarPorLivro(livroId: Long): List<Exemplar> =
        exemplares.filter { it.livroId == livroId && it.ativo }

    fun listarDisponiveis(livroId: Long): List<Exemplar> =
        exemplares.filter {
            it.livroId == livroId &&
                    it.ativo &&
                    it.estado == EstadoExemplar.DISPONIVEL
        }

    fun emprestarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        return try {
            exemplar.emprestar()
            guardar()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    fun disponibilizarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false

        return try {
            exemplar.disponibilizar()
            guardar()
            true
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    fun marcarIndisponivel(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false
        exemplar.marcarIndisponivel()
        guardar()
        return true
    }

    fun desativarExemplar(exemplarId: Long): Boolean {
        val exemplar = pesquisarPorId(exemplarId) ?: return false
        exemplar.desativar()
        guardar()
        return true
    }

    private fun guardar() {
        exemplarRepository.guardarExemplares(exemplares)
    }
}
