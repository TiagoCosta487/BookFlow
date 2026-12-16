# Diagramas de Sequência — BookFlow

Os diagramas seguintes representam a interação entre os principais componentes do BookFlow durante algumas operações essenciais.

## 1. Autenticação

Representa o processo de entrada na aplicação e a identificação do perfil do utilizador.

```mermaid
sequenceDiagram
    actor Utilizador
    participant UI as Interface
    participant AS as AutenticacaoService
    participant CR as ContaRepository
    participant DB as JsonFileStorage

    Utilizador->>UI: Introduz email e palavra-passe
    UI->>AS: autenticar(email, password)
    AS->>CR: procurarPorEmail(email)
    CR->>DB: ler contas
    DB-->>CR: Dados das contas
    CR-->>AS: Conta encontrada

    alt Credenciais válidas e conta ativa
        AS->>AS: Validar palavra-passe
        AS->>AS: Criar sessão
        AS-->>UI: Autenticação bem-sucedida e perfil
        UI-->>Utilizador: Apresentar área correspondente ao perfil
    else Credenciais inválidas ou conta inativa
        AS-->>UI: Erro de autenticação
        UI-->>Utilizador: Apresentar mensagem de erro
    end
```

## 2. Consulta do catálogo

Representa a pesquisa de livros por título, autor ou género.

```mermaid
sequenceDiagram
    actor Utilizador
    participant UI as Interface
    participant CS as CatalogoService
    participant LR as LivroRepository
    participant DB as JsonFileStorage

    Utilizador->>UI: Introduz termo de pesquisa
    UI->>CS: pesquisarLivros(termo)
    CS->>LR: obterTodos()
    LR->>DB: ler livros
    DB-->>LR: Lista de livros
    LR-->>CS: Livros disponíveis
    CS->>CS: Filtrar resultados
    CS-->>UI: Resultados da pesquisa
    UI-->>Utilizador: Apresentar livros e disponibilidade
```

## 3. Registo de empréstimo

Representa o processo de validação e registo de um empréstimo.

```mermaid
sequenceDiagram
    actor Bibliotecario
    participant UI as Interface
    participant ES as EmprestimoService
    participant LeitorR as LeitorRepository
    participant ExemplarR as ExemplarRepository
    participant EmpR as EmprestimoRepository
    participant DB as JsonFileStorage

    Bibliotecario->>UI: Seleciona leitor e exemplar
    UI->>ES: registarEmprestimo(leitorId, exemplarId)

    ES->>LeitorR: procurarPorId(leitorId)
    LeitorR->>DB: ler leitores
    DB-->>LeitorR: Dados do leitor
    LeitorR-->>ES: Leitor

    ES->>ExemplarR: procurarPorId(exemplarId)
    ExemplarR->>DB: ler exemplares
    DB-->>ExemplarR: Dados do exemplar
    ExemplarR-->>ES: Exemplar

    ES->>EmpR: contarEmprestimosAtivos(leitorId)
    EmpR->>DB: ler empréstimos
    DB-->>EmpR: Dados dos empréstimos
    EmpR-->>ES: Número de empréstimos ativos

    alt Leitor ativo, limite respeitado e exemplar disponível
        ES->>ES: Calcular data prevista (+14 dias)
        ES->>EmpR: guardar(emprestimo)
        EmpR->>DB: guardar empréstimo
        DB-->>EmpR: Confirmação
        ES->>ExemplarR: atualizarEstado(EMPRESTADO)
        ExemplarR->>DB: guardar alteração
        DB-->>ExemplarR: Confirmação
        ES-->>UI: Empréstimo registado
        UI-->>Bibliotecario: Apresentar confirmação
    else Alguma regra não é cumprida
        ES-->>UI: Operação recusada
        UI-->>Bibliotecario: Apresentar motivo
    end
```

## 4. Registo de devolução

Representa o registo da devolução e a atualização da disponibilidade do exemplar.

```mermaid
sequenceDiagram
    actor Bibliotecario
    participant UI as Interface
    participant ES as EmprestimoService
    participant EmpR as EmprestimoRepository
    participant ExemplarR as ExemplarRepository
    participant DB as JsonFileStorage

    Bibliotecario->>UI: Seleciona empréstimo ativo
    UI->>ES: registarDevolucao(emprestimoId)

    ES->>EmpR: procurarPorId(emprestimoId)
    EmpR->>DB: ler empréstimos
    DB-->>EmpR: Dados do empréstimo
    EmpR-->>ES: Empréstimo

    alt Empréstimo ativo
        ES->>ES: Criar registo de devolução
        ES->>EmpR: atualizarEstado(CONCLUIDO)
        EmpR->>DB: guardar alteração
        DB-->>EmpR: Confirmação

        ES->>ExemplarR: atualizarEstado(DISPONIVEL)
        ExemplarR->>DB: guardar alteração
        DB-->>ExemplarR: Confirmação

        ES-->>UI: Devolução registada
        UI-->>Bibliotecario: Apresentar confirmação
    else Empréstimo inexistente ou já concluído
        ES-->>UI: Operação recusada
        UI-->>Bibliotecario: Apresentar mensagem de erro
    end
```

## Observações

- Os diagramas representam o comportamento pretendido, não uma implementação já concluída.
- A interface comunica com os serviços, que aplicam as regras de negócio.
- Os repositórios tratam do acesso aos dados através de `JsonFileStorage`.
- O registo de empréstimo deverá validar a existência e atividade do leitor, o limite de empréstimos e a disponibilidade do exemplar.
- Um empréstimo em atraso continua ativo até ser registada a devolução.
- A atualização do empréstimo e do exemplar deverá ser tratada como uma única operação lógica, evitando estados inconsistentes.