package domain.emprestimos


class Exemplar(
    val exemplarId: Long,
    val livroId: Long,
    val codigoBarras: String,
    estado: EstadoExemplar = EstadoExemplar.DISPONIVEL,
    ativo: Boolean = true
) {
    var estado: EstadoExemplar = estado
        private set

    var ativo: Boolean = ativo
        private set

    fun emprestar() {
        require(ativo) { "O exemplar está inativo." }
        require(estado == EstadoExemplar.DISPONIVEL) {
            "O exemplar não está disponível."
        }

        estado = EstadoExemplar.EMPRESTADO
    }

    fun disponibilizar() {
        require(ativo) { "O exemplar está inativo." }
        estado = EstadoExemplar.DISPONIVEL
    }

    fun marcarIndisponivel() {
        estado = EstadoExemplar.INDISPONIVEL
    }

    fun desativar() {
        ativo = false
    }
}
