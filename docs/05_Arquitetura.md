# 5. Arquitetura do Sistema

## 5.1. Visão geral

O BookFlow será desenvolvido como uma aplicação desktop utilizando Kotlin.

A arquitetura será organizada em diferentes camadas, separando a interface gráfica, a lógica de negócio, o modelo de domínio e a persistência de dados.

Esta separação pretende facilitar a manutenção do código, evitar duplicação de funcionalidades e tornar as responsabilidades de cada componente mais claras.

## 5.2. Tecnologias propostas

| Tecnologia | Finalidade |
|---|---|
| Kotlin | Linguagem principal de desenvolvimento. |
| IntelliJ IDEA | Ambiente de desenvolvimento. |
| Compose Desktop | Construção da interface gráfica. |
| Gradle | Gestão do projeto e das dependências. |
| JSON | Formato de armazenamento dos dados. |
| Git | Controlo de versões. |
| GitHub | Alojamento do repositório e acompanhamento do desenvolvimento. |

As tecnologias complementares são decisões de implementação propostas para o projeto. O requisito obrigatório é a utilização de Kotlin.

## 5.3. Organização por camadas

### 1. Camada de apresentação

Responsável pela interface gráfica e pela interação com o utilizador.

Deverá incluir:

- Ecrã de autenticação.
- Menu principal.
- Consulta do catálogo.
- Gestão de livros e exemplares.
- Gestão de leitores.
- Gestão de empréstimos e devoluções.
- Consulta de históricos.
- Gestão de contas e permissões.

As opções apresentadas deverão depender do perfil do utilizador autenticado.

### 2. Camada de serviços

Responsável pela execução das operações e aplicação das regras de negócio.

Inclui:

- `AutenticacaoService`
- `CatalogoService`
- `LeitorService`
- `EmprestimoService`
- `ContaService`
- `ConsultaService`

Esta camada valida as operações antes de solicitar alterações aos repositórios.

### 3. Camada de domínio

Contém as classes que representam os elementos principais do sistema.

Inclui pessoas, contas, livros, exemplares, empréstimos, devoluções e sessões.

Esta camada concentra os dados e comportamentos associados às entidades da aplicação.

### 4. Camada de persistência

Responsável pelo armazenamento e recuperação dos dados.

Os repositórios fazem a ligação entre os serviços e o armazenamento JSON, utilizando a classe `JsonFileStorage` para operações de leitura e escrita.

## 5.4. Persistência de dados

A solução proposta utiliza ficheiros JSON locais.

Os dados serão organizados por categorias, permitindo separar a informação relativa a livros, exemplares, leitores, funcionários, contas e empréstimos.

Estrutura de armazenamento prevista:

```text
data/
├── livros.json
├── exemplares.json
├── leitores.json
├── funcionarios.json
├── contas.json
└── emprestimos.json
```

A aplicação deverá carregar os dados existentes durante a inicialização e atualizar os ficheiros sempre que forem realizadas operações que alterem a informação.

A persistência deverá preservar as relações entre entidades através dos respetivos identificadores.

## 5.5. Organização prevista do código

A estrutura de packages proposta para o projeto Kotlin é:

```text
src/
└── main/
    └── kotlin/
        └── bookflow/
            ├── Main.kt
            │
            ├── models/
            │   ├── Pessoa.kt
            │   ├── Leitor.kt
            │   ├── Funcionario.kt
            │   ├── Bibliotecario.kt
            │   ├── Administrador.kt
            │   ├── Conta.kt
            │   ├── Livro.kt
            │   ├── Autor.kt
            │   ├── GeneroLiterario.kt
            │   ├── Exemplar.kt
            │   ├── Emprestimo.kt
            │   ├── Devolucao.kt
            │   └── Sessao.kt
            │
            ├── repositories/
            │   ├── LivroRepository.kt
            │   ├── ExemplarRepository.kt
            │   ├── LeitorRepository.kt
            │   ├── FuncionarioRepository.kt
            │   ├── ContaRepository.kt
            │   └── EmprestimoRepository.kt
            │
            ├── persistence/
            │   └── JsonFileStorage.kt
            │
            ├── services/
            │   ├── AutenticacaoService.kt
            │   ├── CatalogoService.kt
            │   ├── LeitorService.kt
            │   ├── EmprestimoService.kt
            │   ├── ContaService.kt
            │   └── ConsultaService.kt
            │
            ├── ui/
            │   ├── screens/
            │   └── components/
            │
            └── utils/
```

A estrutura da interface gráfica será detalhada durante a implementação.

## 5.6. Funcionamento geral da aplicação

O funcionamento previsto é o seguinte:

1. O utilizador inicia a aplicação.
2. O sistema carrega os dados persistidos.
3. O utilizador introduz as suas credenciais.
4. O serviço de autenticação valida a conta.
5. A aplicação identifica o perfil de acesso.
6. É apresentado o menu correspondente às permissões do utilizador.
7. As operações solicitadas são processadas pelos serviços.
8. Os repositórios atualizam os dados persistentes.
9. O utilizador pode terminar a sessão ou encerrar a aplicação.

## 5.7. Segurança e controlo de acessos

A aplicação deverá respeitar os diferentes níveis de acesso definidos para os três perfis.

- Os leitores apenas poderão consultar o catálogo e os seus próprios empréstimos.
- Os bibliotecários poderão gerir o catálogo, os leitores, os empréstimos e as devoluções.
- Os administradores poderão gerir as contas dos funcionários e as respetivas permissões.

As palavras-passe não deverão ser armazenadas em texto simples. Deverão ser utilizadas representações protegidas através de hashing adequado.

## 5.8. Decisões de arquitetura

A arquitetura proposta procura garantir:

- Separação entre interface gráfica e lógica de negócio.
- Organização das classes por responsabilidades.
- Reutilização de código através de herança e polimorfismo.
- Facilidade de manutenção e expansão.
- Persistência dos dados entre execuções.
- Implementação das regras de negócio num local centralizado.

A arquitetura poderá ser ajustada durante o desenvolvimento, de acordo com as necessidades identificadas na implementação.