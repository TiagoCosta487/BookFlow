package repository.emprestimos

import domain.emprestimos.Emprestimo
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class EmprestimoRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "emprestimos.json"

    fun guardarEmprestimos(emprestimos: List<Emprestimo>) {
        val dados = emprestimos.map { emprestimo ->
            EmprestimoDados(
                emprestimoId = emprestimo.emprestimoId,
                leitorId = emprestimo.leitorId,
                exemplarId = emprestimo.exemplarId,
                dataEmprestimo = emprestimo.dataEmprestimo,
                dataPrevistaDevolucao = emprestimo.dataPrevistaDevolucao,
                estado = emprestimo.estado
            )
        }

        armazenamento.guardar(
            nomeFicheiro,
            dados,
            ListSerializer(EmprestimoDados.serializer())
        )
    }

    fun carregarEmprestimos(): List<Emprestimo> {
        val dados = armazenamento.carregar(
            nomeFicheiro,
            ListSerializer(EmprestimoDados.serializer())
        ) ?: return emptyList()

        return dados.map { dado ->
            Emprestimo(
                emprestimoId = dado.emprestimoId,
                leitorId = dado.leitorId,
                exemplarId = dado.exemplarId,
                dataEmprestimo = dado.dataEmprestimo,
                dataPrevistaDevolucao = dado.dataPrevistaDevolucao,
                estado = dado.estado
            )
        }
    }

    fun pesquisarPorId(emprestimoId: Long): Emprestimo? {
        return carregarEmprestimos().find {
            it.emprestimoId == emprestimoId
        }
    }

    fun existe(emprestimoId: Long): Boolean {
        return pesquisarPorId(emprestimoId) != null
    }
}
