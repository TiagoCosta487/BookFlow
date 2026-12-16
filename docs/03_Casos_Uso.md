# 3. Casos de Uso

## 3.1. Atores

O sistema possui três atores principais:

### Leitor
Utilizador que consulta o catálogo da biblioteca, pesquisa livros, verifica a disponibilidade dos exemplares e acompanha os seus empréstimos.

### Bibliotecário
Funcionário responsável pela gestão diária da biblioteca, incluindo o catálogo, os leitores, os empréstimos e as devoluções.

### Administrador
Utilizador responsável pela gestão das contas dos funcionários e pela atribuição das respetivas permissões.

## 3.2. Identificação dos casos de uso

| ID | Caso de uso | Atores |
|---|---|---|
| UC01 | Consultar e pesquisar catálogo | Leitor, Bibliotecário |
| UC02 | Gerir catálogo | Bibliotecário |
| UC03 | Gerir leitores | Bibliotecário |
| UC04 | Gerir empréstimos e devoluções | Bibliotecário |
| UC05 | Consultar empréstimos e histórico | Leitor, Bibliotecário |
| UC06 | Identificar empréstimos em atraso | Bibliotecário |
| UC07 | Gerir contas e permissões | Administrador |
| UC08 | Autenticar | Leitor, Bibliotecário, Administrador |

## 3.3. Descrição dos casos de uso

### UC01 — Consultar e pesquisar catálogo

Permite consultar os livros existentes na biblioteca e pesquisar por título, autor ou género literário. O utilizador pode também verificar quantos exemplares de cada livro estão disponíveis.

### UC02 — Gerir catálogo

Permite ao bibliotecário registar novos livros e respetivos exemplares, consultar e atualizar informações e desativar livros do catálogo.

### UC03 — Gerir leitores

Permite ao bibliotecário registar novos leitores, criando automaticamente a respetiva conta de acesso. Permite também consultar, atualizar e desativar leitores.

### UC04 — Gerir empréstimos e devoluções

Permite ao bibliotecário realizar empréstimos de exemplares a leitores e registar as respetivas devoluções. O sistema verifica a disponibilidade dos exemplares e atualiza o seu estado após cada operação.

### UC05 — Consultar empréstimos e histórico

Permite consultar os empréstimos ativos e o histórico de empréstimos.

O bibliotecário pode consultar a informação de qualquer leitor, enquanto o leitor apenas pode consultar os seus próprios empréstimos.

### UC06 — Identificar empréstimos em atraso

Permite ao bibliotecário identificar os empréstimos cuja data prevista de devolução já foi ultrapassada e que ainda não foram devolvidos.

### UC07 — Gerir contas e permissões

Permite ao administrador criar, consultar, atualizar e desativar contas de funcionários, bem como atribuir os respetivos perfis de acesso.

### UC08 — Autenticar

Permite aos utilizadores entrar na aplicação através das suas credenciais.

Após a autenticação, o sistema identifica o perfil do utilizador e disponibiliza apenas as funcionalidades correspondentes às suas permissões.


## 3.4. Regras gerais de utilização

- Todas as operações dependem da autenticação do utilizador.
- As permissões são determinadas pelo perfil associado à conta.
- Os leitores não podem executar operações de gestão.
- Os bibliotecários não podem gerir as contas dos funcionários.
- Apenas os administradores podem gerir as contas e permissões dos funcionários.

