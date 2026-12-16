# Diagrama de Casos de Uso — BookFlow

O diagrama representa as funcionalidades principais do sistema e os três atores identificados nos requisitos.

```mermaid
flowchart LR
    Leitor["👤 Leitor"]
    Bibliotecario["👤 Bibliotecário"]
    Administrador["👤 Administrador"]

    subgraph Sistema["BookFlow — Sistema de Gestão de Bibliotecas"]
        UC01(["UC01 — Consultar e pesquisar catálogo"])
        UC02(["UC02 — Gerir catálogo"])
        UC03(["UC03 — Gerir leitores"])
        UC04(["UC04 — Gerir empréstimos e devoluções"])
        UC05(["UC05 — Consultar empréstimos e histórico"])
        UC06(["UC06 — Identificar empréstimos em atraso"])
        UC07(["UC07 — Gerir contas e permissões"])
        UC08(["UC08 — Autenticar"])
    end

    Leitor --> UC01
    Leitor --> UC05
    Leitor --> UC08

    Bibliotecario --> UC01
    Bibliotecario --> UC02
    Bibliotecario --> UC03
    Bibliotecario --> UC04
    Bibliotecario --> UC05
    Bibliotecario --> UC06
    Bibliotecario --> UC08

    Administrador --> UC07
    Administrador --> UC08
```

## Descrição dos casos de uso

| Identificador | Caso de uso | Ator(es) |
|---|---|---|
| UC01 | Consultar e pesquisar catálogo | Leitor, Bibliotecário |
| UC02 | Gerir catálogo | Bibliotecário |
| UC03 | Gerir leitores | Bibliotecário |
| UC04 | Gerir empréstimos e devoluções | Bibliotecário |
| UC05 | Consultar empréstimos e histórico | Leitor, Bibliotecário |
| UC06 | Identificar empréstimos em atraso | Bibliotecário |
| UC07 | Gerir contas e permissões | Administrador |
| UC08 | Autenticar | Leitor, Bibliotecário, Administrador |

**Nota:** a autenticação é necessária para aceder às funcionalidades protegidas. O perfil associado à conta determina as operações autorizadas.