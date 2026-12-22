
package repository.pessoas

import domain.pessoas.Administrador
import domain.pessoas.Bibliotecario
import domain.pessoas.Funcionario
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class FuncionarioRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        FuncionarioRepository(JsonFileStorage(diretorioTemporario))

    @Test
    fun guardarECarregarDiferentesTiposDeFuncionario() {
        val repositorio = criarRepositorio()

        val administrador = Administrador(
            pessoaId = 1,
            nome = "Administrador",
            contaId = 101,
            codigoFuncionario = "ADM001",
            dataAdmissao = LocalDate.of(2025, 1, 1),
            nivelAcesso = "TOTAL"
        )

        val bibliotecario = Bibliotecario(
            pessoaId = 2,
            nome = "Bibliotecário",
            contaId = 102,
            codigoFuncionario = "BIB001",
            dataAdmissao = LocalDate.of(2025, 2, 1),
            turno = "MANHÃ",
            ativo = false
        )

        repositorio.guardarFuncionarios(
            listOf(administrador, bibliotecario)
        )

        val carregados = repositorio.carregarFuncionarios()

        assertEquals(2, carregados.size)

        assertTrue(carregados[0] is Administrador)
        assertTrue(carregados[1] is Bibliotecario)

        assertEquals("TOTAL", (carregados[0] as Administrador).nivelAcesso)
        assertEquals("MANHÃ", (carregados[1] as Bibliotecario).turno)
        assertFalse(carregados[1].ativo)
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarFuncionarios().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarFuncionario() {
        val repositorio = criarRepositorio()

        val funcionario = Administrador(
            1, "Administrador", 101, "ADM001",
            LocalDate.of(2025, 1, 1), "TOTAL"
        )

        repositorio.guardarFuncionarios(listOf(funcionario))

        assertEquals(
            "Administrador",
            repositorio.pesquisarPorId(1)?.nome
        )
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()

        val funcionario = Administrador(
            1, "Administrador", 101, "ADM001",
            LocalDate.of(2025, 1, 1), "TOTAL"
        )

        repositorio.guardarFuncionarios(listOf(funcionario))

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeFuncionarioEstaGuardado() {
        val repositorio = criarRepositorio()

        val funcionarios: List<Funcionario> = listOf(
            Bibliotecario(
                1, "Bibliotecário", 101, "BIB001",
                LocalDate.of(2025, 1, 1)
            )
        )

        repositorio.guardarFuncionarios(funcionarios)

        assertTrue(repositorio.existe(1))
        assertFalse(repositorio.existe(99))
    }
}
