
package repository.emprestimos

import domain.emprestimos.Emprestimo
import domain.emprestimos.EstadoEmprestimo
import java.nio.file.Path
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.io.TempDir
import repository.JsonFileStorage

class EmprestimoRepositoryTeste {

    @TempDir
    lateinit var diretorioTemporario: Path

    private fun criarRepositorio() =
        EmprestimoRepository(JsonFileStorage(diretorioTemporario))

    private fun criarEmprestimo(
        id: Long,
        estado: EstadoEmprestimo
    ) = Emprestimo(
        emprestimoId = id,
        leitorId = 10,
        exemplarId = 20,
        dataEmprestimo = LocalDate.of(2026, 1, 1),
        dataPrevistaDevolucao = LocalDate.of(2026, 1, 15),
        estado = estado
    )

    @Test
    fun guardarECarregarEmprestimosComDiferentesEstados() {
        val repositorio = criarRepositorio()

        repositorio.guardarEmprestimos(
            listOf(
                criarEmprestimo(1, EstadoEmprestimo.ATIVO),
                criarEmprestimo(2, EstadoEmprestimo.CONCLUIDO),
                criarEmprestimo(3, EstadoEmprestimo.EM_ATRASO)
            )
        )

        val carregados = repositorio.carregarEmprestimos()

        assertEquals(3, carregados.size)
        assertEquals(EstadoEmprestimo.ATIVO, carregados[0].estado)
        assertEquals(EstadoEmprestimo.CONCLUIDO, carregados[1].estado)
        assertEquals(EstadoEmprestimo.EM_ATRASO, carregados[2].estado)

        assertEquals(10L, carregados[0].leitorId)
        assertEquals(20L, carregados[0].exemplarId)
        assertEquals(
            LocalDate.of(2026, 1, 15),
            carregados[0].dataPrevistaDevolucao
        )
    }

    @Test
    fun carregarSemFicheiroDeveDevolverListaVazia() {
        assertTrue(criarRepositorio().carregarEmprestimos().isEmpty())
    }

    @Test
    fun pesquisarPorIdDeveEncontrarEmprestimo() {
        val repositorio = criarRepositorio()
        repositorio.guardarEmprestimos(
            listOf(criarEmprestimo(1, EstadoEmprestimo.ATIVO))
        )

        assertEquals(1L, repositorio.pesquisarPorId(1)?.emprestimoId)
    }

    @Test
    fun pesquisarPorIdInexistenteDeveDevolverNull() {
        val repositorio = criarRepositorio()
        repositorio.guardarEmprestimos(
            listOf(criarEmprestimo(1, EstadoEmprestimo.ATIVO))
        )

        assertNull(repositorio.pesquisarPorId(99))
    }

    @Test
    fun existeDeveIndicarSeEmprestimoEstaGuardado() {
        val repositorio = criarRepositorio()
        repositorio.guardarEmprestimos(
            listOf(criarEmprestimo(1, EstadoEmprestimo.ATIVO))
        )

        assertTrue(repositorio.existe(1))
        assertTrue(!repositorio.existe(99))
    }
}
