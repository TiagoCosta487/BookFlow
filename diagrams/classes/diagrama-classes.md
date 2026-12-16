# Diagrama de Classes — BookFlow

Este diagrama representa a estrutura inicial de classes do BookFlow, incluindo as entidades do domínio, os repositórios de dados e os serviços responsáveis pelas operações da aplicação.

```mermaid
classDiagram
direction TB

class Pessoa {
    <<abstract>>
    +String id
    +String nome
    +String email
    +String telefone
    +Boolean ativo
    +atualizarDados()
    +ativar()
    +desativar()
}

class Leitor {
    +LocalDate dataRegisto
    +consultarHistorico()
    +consultarEmprestimosAtivos()
}

class Funcionario {
    <<abstract>>
    +String numeroFuncionario
    +consultarDados()
}

class Bibliotecario {
    +gerirCatalogo()
    +gerirLeitores()
    +gerirEmprestimos()
}

class Administrador {
    +gerirContas()
    +atribuirPermissoes()
}

class Conta {
    +String id
    +String nomeUtilizador
    +String palavraPasseHash
    +PerfilAcesso perfil
    +Boolean ativa
    +alterarPalavraPasse()
    +alterarPerfil()
    +desativar()
}

class Livro {
    +String id
    +String titulo
    +String isbn
    +Int anoPublicacao
    +String descricao
    +Boolean ativo
    +atualizarDados()
    +desativar()
}

class Autor {
    +String id
    +String nome
    +atualizarNome()
}

class GeneroLiterario {
    +String id
    +String designacao
    +atualizarDesignacao()
}

class Exemplar {
    +String id
    +String livroId
    +EstadoExemplar estado
    +alterarEstado()
    +estaDisponivel()
    +desativar()
}

class Emprestimo {
    +String id
    +String leitorId
    +String exemplarId
    +LocalDate dataEmprestimo
    +LocalDate dataPrevistaDevolucao
    +calcularDataDevolucao()
    +estaAtivo()
    +estaEmAtraso()
}

class Devolucao {
    +String id
    +String emprestimoId
    +LocalDate dataDevolucao
    +registar()
}

class Sessao {
    +Conta contaAtual
    +LocalDateTime dataInicio
    +iniciar()
    +terminar()
    +estaAutenticada()
}

class LivroRepository {
    +guardar()
    +procurarPorId()
    +listar()
    +desativar()
}

class ExemplarRepository {
    +guardar()
    +listarPorLivro()
    +atualizar()
    +desativar()
}

class LeitorRepository {
    +guardar()
    +procurarPorId()
    +listar()
    +atualizar()
}

class FuncionarioRepository {
    +guardar()
    +procurarPorId()
    +listar()
    +atualizar()
}

class ContaRepository {
    +guardar()
    +procurarPorUtilizador()
    +listar()
    +atualizar()
}

class EmprestimoRepository {
    +guardar()
    +listarPorLeitor()
    +listarAtivos()
    +atualizar()
}

class JsonFileStorage {
    +lerFicheiro()
    +escreverFicheiro()
    +existeFicheiro()
}

class AutenticacaoService {
    +autenticar()
    +terminarSessao()
    +verificarPermissao()
}

class CatalogoService {
    +adicionarLivro()
    +atualizarLivro()
    +desativarLivro()
    +pesquisarLivros()
    +gerirExemplares()
}

class LeitorService {
    +registarLeitor()
    +atualizarLeitor()
    +desativarLeitor()
}

class EmprestimoService {
    +realizarEmprestimo()
    +registarDevolucao()
    +verificarDisponibilidade()
    +validarLimiteEmprestimos()
}

class ContaService {
    +criarConta()
    +atualizarConta()
    +desativarConta()
    +atribuirPerfil()
}

class ConsultaService {
    +consultarHistorico()
    +consultarEmprestimosAtivos()
    +identificarAtrasos()
}

Pessoa <|-- Leitor
Pessoa <|-- Funcionario
Funcionario <|-- Bibliotecario
Funcionario <|-- Administrador

Pessoa "1" -- "1" Conta : possui
Livro "1" o-- "1..*" Exemplar : possui
Livro "*" -- "*" Autor : escrito por
Livro "*" --> "1" GeneroLiterario : pertence a
Leitor "1" -- "0..*" Emprestimo : realiza
Exemplar "1" -- "0..*" Emprestimo : participa em
Emprestimo "1" --> "0..1" Devolucao : termina com
Sessao --> Conta : utiliza

AutenticacaoService --> ContaRepository
AutenticacaoService --> Sessao
CatalogoService --> LivroRepository
CatalogoService --> ExemplarRepository
LeitorService --> LeitorRepository
LeitorService --> ContaRepository
LeitorService --> FuncionarioRepository
EmprestimoService --> EmprestimoRepository
EmprestimoService --> ExemplarRepository
ConsultaService --> EmprestimoRepository
ContaService --> ContaRepository
ContaService --> FuncionarioRepository

LivroRepository --> JsonFileStorage
ExemplarRepository --> JsonFileStorage
LeitorRepository --> JsonFileStorage
FuncionarioRepository --> JsonFileStorage
ContaRepository --> JsonFileStorage
EmprestimoRepository --> JsonFileStorage
```

## Legenda

- Herança: representada pelas setas de generalização.
- Associação: representa a relação entre duas classes.
- Composição/agregação: representa relações entre objetos com diferentes níveis de dependência.
- Multiplicidade: indica quantas instâncias podem participar numa relação.

## Observações

1. Um livro pode possuir vários exemplares físicos.
2. Um exemplar pode participar em vários empréstimos ao longo do tempo, mas nunca em mais de um empréstimo ativo simultaneamente.
3. Um leitor pode possuir vários empréstimos ao longo do tempo.
4. Um empréstimo pode ter uma devolução associada.
5. A sessão mantém a referência à conta autenticada.
6. Os serviços utilizam os repositórios para consultar e modificar os dados persistentes.

Este diagrama representa a proposta inicial de arquitetura. Poderá sofrer ajustes durante a implementação, desde que sejam mantidos os requisitos e as regras de negócio definidos para o projeto.