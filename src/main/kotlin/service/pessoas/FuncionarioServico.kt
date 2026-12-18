
package service.pessoas

import domain.pessoas.Funcionario

class FuncionarioServico {

    private val funcionarios = mutableListOf<Funcionario>()

    fun adicionarFuncionario(funcionario: Funcionario): Boolean {
        if (funcionarios.any {
                it.pessoaId == funcionario.pessoaId ||
                        it.codigoFuncionario == funcionario.codigoFuncionario
            }) {
            return false
        }

        funcionarios.add(funcionario)
        return true
    }

    fun listarFuncionarios(): List<Funcionario> {
        return funcionarios.toList()
    }

    fun pesquisarPorId(pessoaId: Long): Funcionario? {
        return funcionarios.find {
            it.pessoaId == pessoaId
        }
    }

    fun pesquisarPorNome(nome: String): List<Funcionario> {
        return funcionarios.filter {
            it.nome.contains(nome, ignoreCase = true)
        }
    }

    fun pesquisarPorCodigo(codigoFuncionario: String): Funcionario? {
        return funcionarios.find {
            it.codigoFuncionario == codigoFuncionario
        }
    }

    fun listarFuncionariosAtivos(): List<Funcionario> {
        return funcionarios.filter { it.ativo }
    }

    fun desativarFuncionario(pessoaId: Long): Boolean {
        val funcionario = pesquisarPorId(pessoaId) ?: return false
        funcionario.desativar()
        return true
    }

    fun reativarFuncionario(pessoaId: Long): Boolean {
        val funcionario = pesquisarPorId(pessoaId) ?: return false
        funcionario.ativar()
        return true
    }
}
