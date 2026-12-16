# 4. Modelação Orientada a Objetos

## 4.1. Introdução

A modelação do BookFlow baseia-se nos requisitos funcionais e nas regras de negócio definidas para a aplicação.

A solução utiliza classes organizadas em três grupos principais:

- Modelo de domínio: representa os elementos e entidades da biblioteca.
- Repositórios e persistência: asseguram o armazenamento e recuperação dos dados.
- Serviços: implementam as operações e regras de negócio da aplicação.

A arquitetura proposta contém 26 classes, procurando garantir que cada uma possui uma responsabilidade concreta e participa no funcionamento do sistema.

## 4.2. Modelo de domínio

### 1. Pessoa

**Tipo:** Classe abstrata.

**Responsabilidade:** Representar os dados comuns às pessoas registadas na aplicação.

**Atributos:**
- `id`: identificador único.
- `nome`: nome completo.
- `email`: endereço de email.
- `telefone`: contacto telefónico.
- `ativo`: indica se a pessoa está ativa.

**Métodos:**
- `atualizarDados()`: atualiza os dados pessoais.
- `ativar()`: ativa a pessoa.
- `desativar()`: desativa a pessoa.

### 2. Leitor

**Tipo:** Classe concreta, derivada de Pessoa.

**Responsabilidade:** Representar os leitores registados na biblioteca.

**Atributos:**
- `dataRegisto`: data de registo na biblioteca.

**Métodos:**
- `consultarHistorico()`: permite consultar o histórico de empréstimos.
- `consultarEmprestimosAtivos()`: permite consultar os empréstimos ainda não devolvidos.

### 3. Funcionario

**Tipo:** Classe abstrata, derivada de Pessoa.

**Responsabilidade:** Representar os funcionários que utilizam o sistema para administrar a biblioteca.

**Atributos:**
- `numeroFuncionario`: identificador interno do funcionário.

**Métodos:**
- `consultarDados()`: consulta os dados do funcionário.

### 4. Bibliotecario

**Tipo:** Classe concreta, derivada de Funcionario.

**Responsabilidade:** Representar o funcionário responsável pelas operações diárias da biblioteca.

**Métodos:**
- `gerirCatalogo()`: executa operações de gestão do catálogo.
- `gerirLeitores()`: executa operações de gestão dos leitores.
- `gerirEmprestimos()`: executa operações de empréstimo e devolução.

### 5. Administrador

**Tipo:** Classe concreta, derivada de Funcionario.

**Responsabilidade:** Representar o administrador responsável pelas contas dos funcionários e respetivas permissões.

**Métodos:**
- `gerirContas()`: permite gerir as contas dos funcionários.
- `atribuirPermissoes()`: permite atribuir perfis de acesso.

### 6. Conta

**Tipo:** Classe concreta.

**Responsabilidade:** Guardar as informações necessárias à autenticação e autorização de cada utilizador.

**Atributos:**
- `id`: identificador único.
- `nomeUtilizador`: nome utilizado no início de sessão.
- `palavraPasseHash`: representação protegida da palavra-passe.
- `perfil`: perfil de acesso associado à conta.
- `ativa`: indica se a conta está ativa.

**Métodos:**
- `alterarPalavraPasse()`: atualiza a palavra-passe protegida.
- `alterarPerfil()`: atualiza o perfil de acesso.
- `desativar()`: desativa a conta.

### 7. Livro

**Tipo:** Classe concreta.

**Responsabilidade:** Representar um título existente no catálogo da biblioteca.

**Atributos:**
- `id`: identificador único.
- `titulo`: título do livro.
- `isbn`: código ISBN.
- `anoPublicacao`: ano de publicação.
- `descricao`: breve descrição.
- `ativo`: indica se o livro está ativo no catálogo.

**Métodos:**
- `atualizarDados()`: atualiza as informações do livro.
- `desativar()`: desativa o livro.

### 8. Autor

**Tipo:** Classe concreta.

**Responsabilidade:** Representar os autores associados aos livros.

**Atributos:**
- `id`: identificador único.
- `nome`: nome do autor.

**Métodos:**
- `atualizarNome()`: atualiza o nome do autor.

### 9. GeneroLiterario

**Tipo:** Classe concreta.

**Responsabilidade:** Representar os géneros literários utilizados na classificação dos livros.

**Atributos:**
- `id`: identificador único.
- `designacao`: nome do género literário.

**Métodos:**
- `atualizarDesignacao()`: atualiza a designação do género.

### 10. Exemplar

**Tipo:** Classe concreta.

**Responsabilidade:** Representar cada cópia física de um livro existente na biblioteca.

**Atributos:**
- `id`: identificador único.
- `livroId`: identificador do livro correspondente.
- `estado`: estado atual do exemplar.

**Métodos:**
- `alterarEstado()`: atualiza o estado do exemplar.
- `estaDisponivel()`: verifica se o exemplar pode ser emprestado.
- `desativar()`: desativa o exemplar.

### 11. Emprestimo

**Tipo:** Classe concreta.

**Responsabilidade:** Registar a associação entre um leitor e um exemplar durante um empréstimo.

**Atributos:**
- `id`: identificador único.
- `leitorId`: identificador do leitor.
- `exemplarId`: identificador do exemplar.
- `dataEmprestimo`: data em que o empréstimo foi realizado.
- `dataPrevistaDevolucao`: data limite para a devolução.

**Métodos:**
- `calcularDataDevolucao()`: calcula o prazo de devolução, correspondente a 14 dias após o empréstimo.
- `estaAtivo()`: verifica se o empréstimo ainda não foi devolvido.
- `estaEmAtraso()`: verifica se a data prevista de devolução já passou.

### 12. Devolucao

**Tipo:** Classe concreta.

**Responsabilidade:** Representar o registo da devolução de um exemplar emprestado.

**Atributos:**
- `id`: identificador único.
- `emprestimoId`: identificador do empréstimo correspondente.
- `dataDevolucao`: data efetiva da devolução.

**Métodos:**
- `registar()`: regista a devolução do exemplar.

### 13. Sessao

**Tipo:** Classe concreta.

**Responsabilidade:** Representar a sessão do utilizador atualmente autenticado.

**Atributos:**
- `contaAtual`: conta associada à sessão.
- `dataInicio`: data e hora de início da sessão.

**Métodos:**
- `iniciar()`: inicia a sessão.
- `terminar()`: termina a sessão.
- `estaAutenticada()`: verifica se existe uma sessão ativa.

## 4.3. Repositórios e persistência

Os repositórios são responsáveis pelo acesso aos dados, evitando que os serviços tenham de lidar diretamente com a leitura e escrita de ficheiros.

### 14. LivroRepository

**Responsabilidade:** Gerir o armazenamento e consulta dos livros.

**Métodos:**
- `guardar()`: guarda um livro.
- `procurarPorId()`: procura um livro pelo identificador.
- `listar()`: devolve os livros existentes.
- `desativar()`: desativa um livro.

### 15. ExemplarRepository

**Responsabilidade:** Gerir os exemplares físicos associados aos livros.

**Métodos:**
- `guardar()`: guarda um exemplar.
- `listarPorLivro()`: consulta os exemplares de determinado livro.
- `atualizar()`: atualiza os dados de um exemplar.
- `desativar()`: desativa um exemplar.

### 16. LeitorRepository

**Responsabilidade:** Gerir os dados dos leitores.

**Métodos:**
- `guardar()`: guarda um leitor.
- `procurarPorId()`: procura um leitor.
- `listar()`: devolve os leitores registados.
- `atualizar()`: atualiza os dados de um leitor.

### 17. FuncionarioRepository

**Responsabilidade:** Gerir os dados dos funcionários, incluindo bibliotecários e administradores.

**Métodos:**
- `guardar()`: guarda um funcionário.
- `procurarPorId()`: procura um funcionário.
- `listar()`: devolve os funcionários registados.
- `atualizar()`: atualiza os dados de um funcionário.

### 18. ContaRepository

**Responsabilidade:** Gerir as contas de acesso à aplicação.

**Métodos:**
- `guardar()`: guarda uma conta.
- `procurarPorUtilizador()`: procura uma conta através do nome de utilizador.
- `listar()`: devolve as contas existentes.
- `atualizar()`: atualiza os dados de uma conta.

### 19. EmprestimoRepository

**Responsabilidade:** Gerir o armazenamento e consulta dos empréstimos.

**Métodos:**
- `guardar()`: guarda um empréstimo.
- `listarPorLeitor()`: consulta os empréstimos de um leitor.
- `listarAtivos()`: consulta os empréstimos ainda ativos.
- `atualizar()`: atualiza os dados de um empréstimo.

### 20. JsonFileStorage

**Responsabilidade:** Assegurar a leitura e escrita de ficheiros JSON utilizados pela aplicação.

**Métodos:**
- `lerFicheiro()`: lê o conteúdo de um ficheiro.
- `escreverFicheiro()`: escreve conteúdo num ficheiro.
- `existeFicheiro()`: verifica se determinado ficheiro existe.

## 4.4. Serviços

Os serviços concentram as operações da aplicação e aplicam as regras de negócio.

### 21. AutenticacaoService

**Responsabilidade:** Gerir a autenticação dos utilizadores.

**Métodos:**
- `autenticar()`: valida as credenciais e inicia uma sessão.
- `terminarSessao()`: termina a sessão atual.
- `verificarPermissao()`: verifica se o utilizador tem acesso a determinada operação.

### 22. CatalogoService

**Responsabilidade:** Gerir o catálogo e os respetivos exemplares.

**Métodos:**
- `adicionarLivro()`: regista um livro.
- `atualizarLivro()`: atualiza os dados de um livro.
- `desativarLivro()`: desativa um livro.
- `pesquisarLivros()`: pesquisa livros por título, autor ou género.
- `gerirExemplares()`: permite gerir os exemplares físicos.

### 23. LeitorService

**Responsabilidade:** Gerir os leitores registados na biblioteca.

**Métodos:**
- `registarLeitor()`: cria um leitor e a respetiva conta de acesso.
- `atualizarLeitor()`: atualiza os dados de um leitor.
- `desativarLeitor()`: desativa um leitor, verificando se não possui empréstimos ativos.

### 24. EmprestimoService

**Responsabilidade:** Gerir os empréstimos e as devoluções.

**Métodos:**
- `realizarEmprestimo()`: regista um empréstimo.
- `registarDevolucao()`: regista a devolução de um exemplar.
- `verificarDisponibilidade()`: verifica se um exemplar está disponível.
- `validarLimiteEmprestimos()`: verifica se o leitor respeita o limite de cinco empréstimos ativos.

### 25. ContaService

**Responsabilidade:** Gerir as contas dos funcionários e respetivas permissões.

**Métodos:**
- `criarConta()`: cria uma conta de funcionário.
- `atualizarConta()`: atualiza os dados de uma conta.
- `desativarConta()`: desativa uma conta.
- `atribuirPerfil()`: atribui um perfil de acesso.

### 26. ConsultaService

**Responsabilidade:** Centralizar as consultas de empréstimos e respetivo histórico.

**Métodos:**
- `consultarHistorico()`: consulta o histórico de empréstimos.
- `consultarEmprestimosAtivos()`: consulta os empréstimos ativos.
- `identificarAtrasos()`: identifica empréstimos fora do prazo previsto.

## 4.5. Herança e polimorfismo

O modelo utiliza herança para representar diferentes tipos de pessoas e funcionários.

A estrutura de herança proposta é:

- `Pessoa` é a classe abstrata principal.
- `Leitor` herda de `Pessoa`.
- `Funcionario` herda de `Pessoa`.
- `Bibliotecario` herda de `Funcionario`.
- `Administrador` herda de `Funcionario`.

Esta estrutura permite reutilizar os atributos e comportamentos comuns, evitando duplicação de código.

O polimorfismo poderá ser aplicado através da utilização de referências do tipo `Pessoa` ou `Funcionario` para representar diferentes subclasses.

## 4.6. Associações entre classes

As principais relações identificadas são:

- Uma pessoa possui uma conta de acesso.
- Um livro pode possuir vários exemplares físicos.
- Um livro pode estar associado a vários autores.
- Cada livro pertence a um género literário.
- Um leitor pode realizar vários empréstimos ao longo do tempo.
- Um exemplar pode participar em vários empréstimos ao longo do tempo, mas apenas num empréstimo ativo de cada vez.
- Um empréstimo pode ter zero ou uma devolução registada.
- Uma sessão está associada à conta autenticada.
- Os serviços utilizam os repositórios para aceder aos dados.
- Os repositórios utilizam o sistema de armazenamento JSON.

## 4.7. Regras de implementação

Durante a implementação, deverão ser respeitadas as seguintes condições:

1. Não permitir empréstimos de exemplares indisponíveis.
2. Não permitir mais de cinco empréstimos ativos por leitor.
3. Calcular automaticamente o prazo de devolução de 14 dias.
4. Não permitir empréstimos a leitores desativados.
5. Não permitir desativar leitores com empréstimos ativos.
6. Não permitir desativar livros ou exemplares com empréstimos ativos.
7. Atualizar o estado do exemplar após empréstimos e devoluções.
8. Impedir que leitores consultem informação pertencente a outros leitores.
9. Garantir que as alterações são guardadas na persistência de dados.

## 4.8. Contagem de classes

| Grupo | Número de classes |
|---|---:|
| Modelo de domínio | 13 |
| Repositórios e persistência | 7 |
| Serviços | 6 |
| **Total** | **26** |

As classes abstratas também são classes efetivas do modelo. Enumeradores, interfaces e outros tipos auxiliares não são utilizados para atingir o número mínimo exigido.

A implementação deverá garantir que todas as classes têm uma responsabilidade concreta e são efetivamente utilizadas pela aplicação.