package repository.emprestimos

import domain.emprestimos.Exemplar
import domain.emprestimos.EstadoExemplar
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class ExemplarRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "exemplares.json"

    fun guardarExemplares(exemplares: List<Exemplar>) {
        val dados = exemplares.map { exemplar ->
            ExemplarDados(
                exemplarId = exemplar.exemplarId,
                livroId = exemplar.livroId,
                codigoBarras = exemplar.codigoBarras,
                estado = exemplar.estado,
                ativo = exemplar.ativo
            )
        }

        armazenamento.guardar(
            nomeFicheiro,
            dados,
            ListSerializer(ExemplarDados.serializer())
        )
    }

    fun carregarExemplares(): List<Exemplar> {
        val dados = armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(ExemplarDados.serializer())
        ) ?: return emptyList()

        return dados.map { exemplarDados ->
            reconstruirExemplar(exemplarDados)
        }
    }

    fun pesquisarPorId(exemplarId: Long): Exemplar? {
        return carregarExemplares().find {
            it.exemplarId == exemplarId
        }
    }

    fun existe(exemplarId: Long): Boolean {
        return pesquisarPorId(exemplarId) != null
    }

    private fun reconstruirExemplar(dados: ExemplarDados): Exemplar {
        val exemplar = Exemplar(
            exemplarId = dados.exemplarId,
            livroId = dados.livroId,
            codigoBarras = dados.codigoBarras
        )

        when (dados.estado) {
            EstadoExemplar.DISPONIVEL -> Unit
            EstadoExemplar.EMPRESTADO -> exemplar.emprestar()
            EstadoExemplar.INDISPONIVEL -> exemplar.marcarIndisponivel()
        }

        if (!dados.ativo) {
            exemplar.desativar()
        }

        return exemplar
    }
}

