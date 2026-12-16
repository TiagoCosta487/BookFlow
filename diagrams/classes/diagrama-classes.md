# Diagrama de Classes — BookFlow

Este diagrama representa a estrutura proposta para o BookFlow, incluindo as classes do domínio, as classes responsáveis pela persistência e os serviços que implementam as operações e regras de negócio.

A modelação contempla 26 classes, organizadas em três grupos: domínio, persistência e serviços.

```mermaid
classDiagram
direction TB

namespace Dominio {
    class Pessoa {
        <<abstract>>
        +Long pessoaId
        +String nome
        +Long contaId
        +Boolean ativo
    }

    class Leitor {
        +LocalDate dataRegisto
        +String telefone
    }

    class Funcionario {
        <<abstract>>
        +String codigoFuncionario
        +LocalDate dataAdmissao
    }

    class Bibliotecario {
        +String turno
    }

    class Administrador {
        +String nivelAcesso
    }

    class Conta {
        +Long contaId
        +String email
        +String passwordHash
        +PerfilAcesso perfil
        +Boolean ativa
        +LocalDateTime dataCriacao
    }

    class Livro {
        +Long livroId
        +String titulo
        +String isbn
        +Int anoPublicacao
        +String sinopse
        +Long generoId
        +List~Long~ autorIds
        +Boolean ativo
    }

    class Autor {
        +Long autorId
        +String nome
        +String nacionalidade
    }

    class GeneroLiterario {
        +Long generoId
        +String nome
        +String descricao
    }

    class Exemplar {
        +Long exemplarId
        +Long livroId
        +String codigoBarras
        +EstadoExemplar estado
        +Boolean ativo
    }

    class Emprestimo {
        +Long emprestimoId
        +Long leitorId
        +Long exemplarId
        +LocalDate dataEmprestimo
        +LocalDate dataPrevistaDevolucao
        +EstadoEmprestimo estado
    }

    class Devolucao {
        +Long devolucaoId
        +Long emprestimoId
        +LocalDate dataDevolucao
        +String observacoes
    }

    class Sessao {
        +String sessaoId
        +Long contaId
        +LocalDateTime inicio
        +LocalDateTime fim
    }

    class PerfilAcesso {
        <<enumeration>>
        LEITOR
        BIBLIOTECARIO
        ADMINISTRADOR
    }

    class EstadoExemplar {
        <<enumeration>>
        DISPONIVEL
        EMPRESTADO
        INDISPONIVEL
    }

    class EstadoEmprestimo {
        <<enumeration>>
        ATIVO
        CONCLUIDO
        EM_ATRASO
    }
}

namespace Persistencia {
    class LivroRepository {
        -JsonFileStorage storage
    }

    class ExemplarRepository {
        -JsonFileStorage storage
    }

    class LeitorRepository {
        -JsonFileStorage storage
    }

    class FuncionarioRepository {
        -JsonFileStorage storage
    }

    class ContaRepository {
        -JsonFileStorage storage
    }

    class EmprestimoRepository {
        -JsonFileStorage storage
    }

    class JsonFileStorage {
        -Path diretorioDados
    }
}

namespace Servicos {
    class AutenticacaoService {
        -ContaRepository contaRepository
    }

    class CatalogoService {
        -LivroRepository livroRepository
        -ExemplarRepository exemplarRepository
    }

    class LeitorService {
        -LeitorRepository leitorRepository
        -ContaRepository contaRepository
        -EmprestimoRepository emprestimoRepository
    }

    class EmprestimoService {
        -EmprestimoRepository emprestimoRepository
        -ExemplarRepository exemplarRepository
        -LeitorRepository leitorRepository
    }

    class ContaService {
        -ContaRepository contaRepository
        -FuncionarioRepository funcionarioRepository
    }

    class ConsultaService {
        -EmprestimoRepository emprestimoRepository
        -LeitorRepository leitorRepository
    }
}

Pessoa <|-- Leitor
Pessoa <|-- Funcionario
Funcionario <|-- Bibliotecario
Funcionario <|-- Administrador

Pessoa "1" -- "1" Conta : possui
Sessao "*" --> "1" Conta : utiliza

Livro "1" o-- "1..*" Exemplar : possui
Livro "*" -- "*" Autor : escrito por
Livro "*" --> "1" GeneroLiterario : pertence a

Leitor "1" -- "0..*" Emprestimo : realiza
Exemplar "1" -- "0..*" Emprestimo : participa em
Emprestimo "1" --> "0..1" Devolucao : termina com

Conta --> PerfilAcesso : possui perfil
Exemplar --> EstadoExemplar : possui estado
Emprestimo --> EstadoEmprestimo : possui estado

AutenticacaoService --> ContaRepository
AutenticacaoService --> Sessao

CatalogoService --> LivroRepository
CatalogoService --> ExemplarRepository

LeitorService --> LeitorRepository
LeitorService --> ContaRepository
LeitorService --> EmprestimoRepository

EmprestimoService --> EmprestimoRepository
EmprestimoService --> ExemplarRepository
EmprestimoService --> LeitorRepository

ContaService --> ContaRepository
ContaService --> FuncionarioRepository

ConsultaService --> EmprestimoRepository
ConsultaService --> LeitorRepository

LivroRepository --> JsonFileStorage
ExemplarRepository --> JsonFileStorage
LeitorRepository --> JsonFileStorage
FuncionarioRepository --> JsonFileStorage
ContaRepository --> JsonFileStorage
EmprestimoRepository --> JsonFileStorage
```

## Legenda

- **Herança:** representada pelas setas de generalização, indicando que uma classe herda de outra.
- **Associação:** representa a relação entre duas classes.
- **Agregação:** representa uma relação em que os objetos associados mantêm a sua identidade própria.
- **Multiplicidade:** indica o número de instâncias que podem participar numa relação.
- **Enumeração:** define um conjunto limitado de valores possíveis para determinado atributo.

## Organização das classes

| Grupo | Classes | Quantidade |
|---|---|---:|
| Domínio | Pessoa, Leitor, Funcionario, Bibliotecario, Administrador, Conta, Livro, Autor, GeneroLiterario, Exemplar, Emprestimo, Devolucao, Sessao | 13 |
| Persistência | LivroRepository, ExemplarRepository, LeitorRepository, FuncionarioRepository, ContaRepository, EmprestimoRepository, JsonFileStorage | 7 |
| Serviços | AutenticacaoService, CatalogoService, LeitorService, EmprestimoService, ContaService, ConsultaService | 6 |
| **Total** | | **26** |

As três enumerações apresentadas no diagrama são elementos auxiliares e não estão incluídas na contagem das 26 classes.

## Observações

1. Uma pessoa pode ser um leitor ou um funcionário. Os funcionários podem ser bibliotecários ou administradores.
2. Cada pessoa possui uma conta associada, utilizada para autenticação e controlo de permissões.
3. Um livro pode possuir vários exemplares físicos.
4. Um exemplar pode participar em vários empréstimos ao longo do tempo, mas apenas num empréstimo ativo de cada vez.
5. Um leitor pode possuir vários empréstimos ao longo do tempo, respeitando o limite de cinco empréstimos ativos.
6. Um empréstimo tem um prazo fixo de 14 dias e pode originar uma devolução.
7. Um empréstimo em atraso continua ativo até ser registada a devolução.
8. Os serviços comunicam com os repositórios para executar operações sobre os dados persistentes.
9. Os repositórios utilizam `JsonFileStorage` para guardar e recuperar os dados em formato JSON.
10. As associações entre objetos deverão utilizar identificadores sempre que isso facilite a persistência e evite referências circulares.

Este diagrama representa a modelação prevista para a implementação. Poderá sofrer ajustes durante o desenvolvimento, desde que sejam preservados os requisitos funcionais, as regras de negócio e a organização geral da aplicação.
