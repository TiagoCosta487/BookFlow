package domain.pessoas

import java.time.LocalDate

class Leitor(
    pessoaId: Long,
    nome: String,
    contaId: Long,
    val dataRegisto: LocalDate,
    val telefone: String? = null,
    ativo: Boolean = true
) : Pessoa(pessoaId, nome, contaId, ativo)


