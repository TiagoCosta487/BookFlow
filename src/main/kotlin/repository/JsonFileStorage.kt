package repository


import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString

class JsonFileStorage(
    val diretorioDados: Path = Paths.get("data")
) {

    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun <T> guardar(
        nomeFicheiro: String,
        dados: T,
        serializer: KSerializer<T>
    ) {
        val caminho = obterCaminho(nomeFicheiro)

        Files.createDirectories(diretorioDados)

        val conteudo = json.encodeToString(serializer, dados)

        Files.writeString(
            caminho,
            conteudo,
            StandardCharsets.UTF_8
        )
    }

    fun <T> carregar(
        nomeFicheiro: String,
        serializer: KSerializer<T>
    ): T? {
        val caminho = obterCaminho(nomeFicheiro)

        if (!Files.exists(caminho)) {
            return null
        }

        val conteudo = Files.readString(
            caminho,
            StandardCharsets.UTF_8
        )

        return json.decodeFromString(serializer, conteudo)
    }

    fun existe(nomeFicheiro: String): Boolean {
        return Files.exists(obterCaminho(nomeFicheiro))
    }

    private fun obterCaminho(nomeFicheiro: String): Path {
        require(nomeFicheiro.isNotBlank()) {
            "O nome do ficheiro não pode estar vazio."
        }

        val nome = Paths.get(nomeFicheiro)

        require(!nome.isAbsolute && nome.nameCount == 1) {
            "Indica apenas o nome do ficheiro, sem diretórios."
        }

        return diretorioDados.resolve(nome)
    }
}
