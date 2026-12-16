package domain.pessoas

import java.time.LocalDate

class Bibliotecario(
    pessoaId: Long,
    nome: String,
    contaId: Long,
    codigoFuncionario: String,
    dataAdmissao: LocalDate,
    val turno: String? = null,
    ativo: Boolean = true
) : Funcionario(
    pessoaId,
    nome,
    contaId,
    codigoFuncionario,
    dataAdmissao,
    ativo
)
