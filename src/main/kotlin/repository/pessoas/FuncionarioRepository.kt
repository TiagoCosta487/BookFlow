package repository.pessoas

import domain.pessoas.Administrador
import domain.pessoas.Bibliotecario
import domain.pessoas.Funcionario
import kotlinx.serialization.builtins.ListSerializer
import repository.JsonFileStorage

class FuncionarioRepository(
    private val armazenamento: JsonFileStorage = JsonFileStorage()
) {

    private val nomeFicheiro = "funcionarios.json"

    private val serializador = ListSerializer(FuncionarioDados.serializer())

    fun guardarFuncionarios(funcionarios: List<Funcionario>) {
        val dados: List<FuncionarioDados> = funcionarios.map { funcionario ->
            when (funcionario) {
                is Administrador -> FuncionarioDados(
                    tipo = TipoFuncionarioDados.ADMINISTRADOR,
                    pessoaId = funcionario.pessoaId,
                    nome = funcionario.nome,
                    contaId = funcionario.contaId,
                    codigoFuncionario = funcionario.codigoFuncionario,
                    dataAdmissao = funcionario.dataAdmissao,
                    ativo = funcionario.ativo,
                    nivelAcesso = funcionario.nivelAcesso
                )

                is Bibliotecario -> FuncionarioDados(
                    tipo = TipoFuncionarioDados.BIBLIOTECARIO,
                    pessoaId = funcionario.pessoaId,
                    nome = funcionario.nome,
                    contaId = funcionario.contaId,
                    codigoFuncionario = funcionario.codigoFuncionario,
                    dataAdmissao = funcionario.dataAdmissao,
                    ativo = funcionario.ativo,
                    turno = funcionario.turno
                )

                else -> throw IllegalArgumentException(
                    "Tipo de funcionário não suportado: ${funcionario::class.simpleName}"
                )
            }
        }

        armazenamento.guardar(
            nomeFicheiro,
            dados,
            serializador
        )
    }

    fun carregarFuncionarios(): List<Funcionario> {
        val dados: List<FuncionarioDados> = armazenamento.carregar(
            nomeFicheiro,
            serializador
        ) ?: return emptyList()

        return dados.map { dado ->
            when (dado.tipo) {
                TipoFuncionarioDados.ADMINISTRADOR ->
                    Administrador(
                        pessoaId = dado.pessoaId,
                        nome = dado.nome,
                        contaId = dado.contaId,
                        codigoFuncionario = dado.codigoFuncionario,
                        dataAdmissao = dado.dataAdmissao,
                        nivelAcesso = requireNotNull(dado.nivelAcesso),
                        ativo = dado.ativo
                    )

                TipoFuncionarioDados.BIBLIOTECARIO ->
                    Bibliotecario(
                        pessoaId = dado.pessoaId,
                        nome = dado.nome,
                        contaId = dado.contaId,
                        codigoFuncionario = dado.codigoFuncionario,
                        dataAdmissao = dado.dataAdmissao,
                        turno = dado.turno,
                        ativo = dado.ativo
                    )
            }
        }
    }

    fun pesquisarPorId(pessoaId: Long): Funcionario? {
        return carregarFuncionarios().find {
            it.pessoaId == pessoaId
        }
    }

    fun existe(pessoaId: Long): Boolean {
        return pesquisarPorId(pessoaId) != null
    }
}
