package domain.pessoas

import java.time.LocalDate

class Administrador(
    pessoaId: Long,
    nome: String,
    contaId: Long,
    codigoFuncionario: String,
    dataAdmissao: LocalDate,
    val nivelAcesso: String,
    ativo: Boolean = true
) : Funcionario(
    pessoaId,
    nome,
    contaId,
    codigoFuncionario,
    dataAdmissao,
    ativo
)
