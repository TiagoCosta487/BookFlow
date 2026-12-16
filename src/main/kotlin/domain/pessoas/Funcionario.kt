package domain.pessoas

import java.time.LocalDate

abstract class Funcionario(
    pessoaId: Long,
    nome: String,
    contaId: Long,
    val codigoFuncionario: String,
    val dataAdmissao: LocalDate,
    ativo: Boolean = true
) : Pessoa(pessoaId, nome, contaId, ativo)

