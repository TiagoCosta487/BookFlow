
package service.pessoas

import domain.contas.PerfilAcesso
import domain.pessoas.Administrador
import domain.pessoas.Bibliotecario
import domain.pessoas.Funcionario
import domain.pessoas.Leitor
import service.contas.ContaServico

class PessoaContaServico(
    private val contaServico: ContaServico,
    private val leitorServico: LeitorServico,
    private val funcionarioServico: FuncionarioServico
) {

    fun associarLeitor(leitor: Leitor): Boolean {
        val conta = contaServico.pesquisarPorId(leitor.contaId)
            ?: return false

        if (!conta.ativa || conta.perfil != PerfilAcesso.LEITOR) {
            return false
        }

        val idJaUtilizado = leitorServico.listarLeitores().any {
            it.pessoaId == leitor.pessoaId
        } || funcionarioServico.listarFuncionarios().any {
            it.pessoaId == leitor.pessoaId
        }

        val contaJaAssociada = leitorServico.listarLeitores().any {
            it.contaId == leitor.contaId
        } || funcionarioServico.listarFuncionarios().any {
            it.contaId == leitor.contaId
        }

        if (idJaUtilizado || contaJaAssociada) {
            return false
        }

        return leitorServico.adicionarLeitor(leitor)
    }

    fun associarFuncionario(funcionario: Funcionario): Boolean {
        val perfilEsperado = when (funcionario) {
            is Bibliotecario -> PerfilAcesso.BIBLIOTECARIO
            is Administrador -> PerfilAcesso.ADMINISTRADOR
            else -> return false
        }

        val conta = contaServico.pesquisarPorId(funcionario.contaId)
            ?: return false

        if (!conta.ativa || conta.perfil != perfilEsperado) {
            return false
        }

        val idJaUtilizado = leitorServico.listarLeitores().any {
            it.pessoaId == funcionario.pessoaId
        } || funcionarioServico.listarFuncionarios().any {
            it.pessoaId == funcionario.pessoaId
        }

        val contaJaAssociada = leitorServico.listarLeitores().any {
            it.contaId == funcionario.contaId
        } || funcionarioServico.listarFuncionarios().any {
            it.contaId == funcionario.contaId
        }

        if (idJaUtilizado || contaJaAssociada) {
            return false
        }

        return funcionarioServico.adicionarFuncionario(funcionario)
    }

    fun desativarLeitor(pessoaId: Long): Boolean {
        val leitor = leitorServico.pesquisarPorId(pessoaId)
            ?: return false

        if (!leitor.ativo) return false

        val conta = contaServico.pesquisarPorId(leitor.contaId)
            ?: return false

        if (conta.ativa && !contaServico.desativarConta(leitor.contaId)) {
            return false
        }

        return leitorServico.desativarLeitor(pessoaId)
    }

    fun reativarLeitor(pessoaId: Long): Boolean {
        val leitor = leitorServico.pesquisarPorId(pessoaId)
            ?: return false

        if (leitor.ativo) return false

        val conta = contaServico.pesquisarPorId(leitor.contaId)
            ?: return false

        if (!conta.ativa) return false

        return leitorServico.reativarLeitor(pessoaId)
    }

    fun desativarFuncionario(pessoaId: Long): Boolean {
        val funcionario = funcionarioServico.pesquisarPorId(pessoaId)
            ?: return false

        if (!funcionario.ativo) return false

        val conta = contaServico.pesquisarPorId(funcionario.contaId)
            ?: return false

        if (conta.ativa &&
            !contaServico.desativarConta(funcionario.contaId)
        ) {
            return false
        }

        return funcionarioServico.desativarFuncionario(pessoaId)
    }

    fun reativarFuncionario(pessoaId: Long): Boolean {
        val funcionario = funcionarioServico.pesquisarPorId(pessoaId)
            ?: return false

        if (funcionario.ativo) return false

        val conta = contaServico.pesquisarPorId(funcionario.contaId)
            ?: return false

        if (!conta.ativa) return false

        return funcionarioServico.reativarFuncionario(pessoaId)
    }
}
