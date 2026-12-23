
package service.pessoas

import domain.contas.PerfilAcesso
import domain.pessoas.Administrador
import domain.pessoas.Bibliotecario
import domain.pessoas.Leitor
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage
import repository.contas.ContaRepository
import repository.pessoas.FuncionarioRepository
import repository.pessoas.LeitorRepository
import service.contas.ContaServico

class PessoaContaServicoTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private lateinit var contaServico: ContaServico
    private lateinit var leitorServico: LeitorServico
    private lateinit var funcionarioServico: FuncionarioServico
    private lateinit var servico: PessoaContaServico

    @BeforeEach
    fun preparar() {
        val armazenamento = JsonFileStorage(diretorioTemporario)

        contaServico = ContaServico(
            ContaRepository(armazenamento)
        )

        leitorServico = LeitorServico(
            LeitorRepository(armazenamento)
        )

        funcionarioServico = FuncionarioServico(
            FuncionarioRepository(armazenamento)
        )

        servico = PessoaContaServico(
            contaServico,
            leitorServico,
            funcionarioServico
        )
    }

    private fun recarregarServicos() {
        val armazenamento = JsonFileStorage(diretorioTemporario)

        contaServico = ContaServico(
            ContaRepository(armazenamento)
        )

        leitorServico = LeitorServico(
            LeitorRepository(armazenamento)
        )

        funcionarioServico = FuncionarioServico(
            FuncionarioRepository(armazenamento)
        )

        servico = PessoaContaServico(
            contaServico,
            leitorServico,
            funcionarioServico
        )
    }

    private fun criarConta(
        id: Long,
        perfil: PerfilAcesso
    ) {
        assertTrue(
            contaServico.adicionarConta(
                id,
                "utilizador$id@bookflow.pt",
                "PalavraPasse123",
                perfil
            )
        )
    }

    private fun criarLeitor(
        pessoaId: Long = 1,
        contaId: Long = 1
    ) = Leitor(
        pessoaId = pessoaId,
        nome = "Ana Silva",
        contaId = contaId,
        dataRegisto = LocalDate.of(2026, 1, 1)
    )

    private fun criarBibliotecario(
        pessoaId: Long = 1,
        contaId: Long = 1
    ) = Bibliotecario(
        pessoaId = pessoaId,
        nome = "João Silva",
        contaId = contaId,
        codigoFuncionario = "BIB001",
        dataAdmissao = LocalDate.of(2025, 1, 1)
    )

    @Test
    fun associarLeitorAContaValida() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertTrue(servico.associarLeitor(criarLeitor()))
    }

    @Test
    fun rejeitarLeitorSemConta() {
        assertFalse(servico.associarLeitor(criarLeitor()))
    }

    @Test
    fun rejeitarLeitorComPerfilIncorreto() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)

        assertFalse(servico.associarLeitor(criarLeitor()))
    }

    @Test
    fun rejeitarLeitorComContaInativa() {
        criarConta(1, PerfilAcesso.LEITOR)
        contaServico.desativarConta(1)

        assertFalse(servico.associarLeitor(criarLeitor()))
    }

    @Test
    fun rejeitarAssociacaoDeContaJaUtilizada() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertTrue(servico.associarLeitor(criarLeitor(1, 1)))

        assertFalse(
            servico.associarLeitor(
                criarLeitor(pessoaId = 2, contaId = 1)
            )
        )
    }

    @Test
    fun associarBibliotecarioAContaValida() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)

        assertTrue(
            servico.associarFuncionario(criarBibliotecario())
        )
    }

    @Test
    fun rejeitarFuncionarioComPerfilIncorreto() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertFalse(
            servico.associarFuncionario(criarBibliotecario())
        )
    }

    @Test
    fun associarAdministradorAContaValida() {
        criarConta(1, PerfilAcesso.ADMINISTRADOR)

        val administrador = Administrador(
            pessoaId = 1,
            nome = "Administrador",
            contaId = 1,
            codigoFuncionario = "ADM001",
            dataAdmissao = LocalDate.of(2025, 1, 1),
            nivelAcesso = "TOTAL"
        )

        assertTrue(servico.associarFuncionario(administrador))
    }

    @Test
    fun rejeitarIdentificadorDePessoaDuplicadoEntreTipos() {
        criarConta(1, PerfilAcesso.LEITOR)
        criarConta(2, PerfilAcesso.BIBLIOTECARIO)

        assertTrue(
            servico.associarLeitor(
                criarLeitor(pessoaId = 10, contaId = 1)
            )
        )

        assertFalse(
            servico.associarFuncionario(
                criarBibliotecario(pessoaId = 10, contaId = 2)
            )
        )
    }

    @Test
    fun persistirLeitorAssociado() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertTrue(servico.associarLeitor(criarLeitor()))

        val leitoresGuardados = LeitorRepository(
            JsonFileStorage(diretorioTemporario)
        ).carregarLeitores()

        assertTrue(leitoresGuardados.any {
            it.pessoaId == 1L && it.contaId == 1L
        })
    }

    @Test
    fun persistirBibliotecarioAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)

        assertTrue(
            servico.associarFuncionario(criarBibliotecario())
        )

        recarregarServicos()

        assertTrue(
            funcionarioServico.listarFuncionarios().any {
                it.pessoaId == 1L && it is Bibliotecario
            }
        )
    }

    @Test
    fun persistirAdministradorAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.ADMINISTRADOR)

        val administrador = Administrador(
            pessoaId = 1,
            nome = "Administrador",
            contaId = 1,
            codigoFuncionario = "ADM001",
            dataAdmissao = LocalDate.of(2025, 1, 1),
            nivelAcesso = "TOTAL"
        )

        assertTrue(servico.associarFuncionario(administrador))

        recarregarServicos()

        assertTrue(
            funcionarioServico.listarFuncionarios().any {
                it.pessoaId == 1L && it is Administrador
            }
        )
    }

    @Test
    fun rejeitarIdDePessoaDuplicadoAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertTrue(
            servico.associarLeitor(
                criarLeitor(pessoaId = 10, contaId = 1)
            )
        )

        recarregarServicos()
        criarConta(2, PerfilAcesso.BIBLIOTECARIO)

        assertFalse(
            servico.associarFuncionario(
                criarBibliotecario(pessoaId = 10, contaId = 2)
            )
        )
    }

    @Test
    fun rejeitarContaJaAssociadaAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.LEITOR)

        assertTrue(
            servico.associarLeitor(
                criarLeitor(pessoaId = 10, contaId = 1)
            )
        )

        recarregarServicos()

        assertFalse(
            servico.associarLeitor(
                criarLeitor(pessoaId = 11, contaId = 1)
            )
        )
    }


    @Test
    fun desativarLeitorTambemDesativaConta() {
        criarConta(1, PerfilAcesso.LEITOR)
        assertTrue(servico.associarLeitor(criarLeitor()))

        assertTrue(servico.desativarLeitor(1))

        assertFalse(leitorServico.pesquisarPorId(1)!!.ativo)
        assertFalse(contaServico.pesquisarPorId(1)!!.ativa)

        assertFalse(
            contaServico.autenticar(
                "utilizador1@bookflow.pt",
                "PalavraPasse123"
            ) != null
        )
    }

    @Test
    fun desativarFuncionarioTambemDesativaConta() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)
        assertTrue(servico.associarFuncionario(criarBibliotecario()))

        assertTrue(servico.desativarFuncionario(1))

        assertFalse(funcionarioServico.pesquisarPorId(1)!!.ativo)
        assertFalse(contaServico.pesquisarPorId(1)!!.ativa)
    }

    @Test
    fun naoReativarLeitorComContaInativa() {
        criarConta(1, PerfilAcesso.LEITOR)
        assertTrue(servico.associarLeitor(criarLeitor()))

        assertTrue(servico.desativarLeitor(1))

        assertFalse(servico.reativarLeitor(1))
        assertFalse(leitorServico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun naoReativarFuncionarioComContaInativa() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)
        assertTrue(servico.associarFuncionario(criarBibliotecario()))

        assertTrue(servico.desativarFuncionario(1))

        assertFalse(servico.reativarFuncionario(1))
        assertFalse(funcionarioServico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun reativarLeitorDepoisDeAtivarConta() {
        criarConta(1, PerfilAcesso.LEITOR)
        assertTrue(servico.associarLeitor(criarLeitor()))

        assertTrue(servico.desativarLeitor(1))
        assertTrue(contaServico.ativarConta(1))

        assertTrue(servico.reativarLeitor(1))
        assertTrue(leitorServico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun reativarFuncionarioDepoisDeAtivarConta() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)
        assertTrue(servico.associarFuncionario(criarBibliotecario()))

        assertTrue(servico.desativarFuncionario(1))
        assertTrue(contaServico.ativarConta(1))

        assertTrue(servico.reativarFuncionario(1))
        assertTrue(funcionarioServico.pesquisarPorId(1)!!.ativo)
    }

    @Test
    fun persistirDesativacaoDeLeitorAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.LEITOR)
        assertTrue(servico.associarLeitor(criarLeitor()))

        assertTrue(servico.desativarLeitor(1))
        recarregarServicos()

        assertFalse(leitorServico.pesquisarPorId(1)!!.ativo)
        assertFalse(contaServico.pesquisarPorId(1)!!.ativa)
    }

    @Test
    fun persistirDesativacaoDeFuncionarioAposReiniciarServicos() {
        criarConta(1, PerfilAcesso.BIBLIOTECARIO)
        assertTrue(servico.associarFuncionario(criarBibliotecario()))

        assertTrue(servico.desativarFuncionario(1))
        recarregarServicos()

        assertFalse(funcionarioServico.pesquisarPorId(1)!!.ativo)
        assertFalse(contaServico.pesquisarPorId(1)!!.ativa)
    }

}
