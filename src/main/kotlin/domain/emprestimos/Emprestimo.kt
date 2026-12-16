package domain.emprestimos


import java.time.LocalDate

class Emprestimo(
    val emprestimoId: Long,
    val leitorId: Long,
    val exemplarId: Long,
    val dataEmprestimo: LocalDate,
    val dataPrevistaDevolucao: LocalDate = dataEmprestimo.plusDays(14),
    estado: EstadoEmprestimo = EstadoEmprestimo.ATIVO
) {
    var estado: EstadoEmprestimo = estado
        private set

    fun verificarAtraso(dataAtual: LocalDate = LocalDate.now()) {
        if (
            estado == EstadoEmprestimo.ATIVO &&
            dataAtual.isAfter(dataPrevistaDevolucao)
        ) {
            estado = EstadoEmprestimo.EM_ATRASO
        }
    }

    fun concluir() {
        require(
            estado == EstadoEmprestimo.ATIVO ||
                    estado == EstadoEmprestimo.EM_ATRASO
        ) { "Este empréstimo já foi concluído." }

        estado = EstadoEmprestimo.CONCLUIDO
    }
}
