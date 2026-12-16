# 4. Modelação do Sistema

## 4.1. Identificação das entidades e classes

A modelação do BookFlow está organizada em três grupos:

- **Domínio:** classes que representam os elementos e conceitos da biblioteca.
- **Persistência:** classes responsáveis por guardar, recuperar e organizar os dados.
- **Serviços:** classes que implementam as operações e regras de negócio da aplicação.

A proposta inicial contempla 26 classes. A contagem considera classes concretas e abstratas utilizadas na estrutura da aplicação. Tipos enumerados de apoio, como estados e perfis, não estão incluídos nessa contagem.

## 4.2. Classes do domínio

### 1. Pessoa

**Tipo:** classe abstrata.

**Descrição:** representa a informação comum a todas as pessoas registadas no sistema. Serve de base à hierarquia de leitores e funcionários.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `pessoaId` | `Long` | Identificador único da pessoa. |
| `nome` | `String` | Nome completo da pessoa. |
| `contaId` | `Long` | Identificador da conta de acesso associada. |
| `ativo` | `Boolean` | Indica se a pessoa está ativa no sistema. |

**Responsabilidades:** disponibilizar os dados comuns às subclasses e permitir a identificação da pessoa associada a uma conta.

### 2. Leitor

**Tipo:** classe concreta; herda de `Pessoa`.

**Descrição:** representa uma pessoa registada na biblioteca que pode consultar o catálogo e requisitar livros.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `dataRegisto` | `LocalDate` | Data em que o leitor foi registado. |
| `telefone` | `String?` | Contacto telefónico, quando fornecido. |

**Responsabilidades:** representar o leitor e manter os seus dados específicos. As operações de empréstimo e consulta serão coordenadas pelos serviços correspondentes.

### 3. Funcionario

**Tipo:** classe abstrata; herda de `Pessoa`.

**Descrição:** representa os funcionários da biblioteca e constitui a base das classes `Bibliotecario` e `Administrador`.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `codigoFuncionario` | `String` | Código interno de identificação do funcionário. |
| `dataAdmissao` | `LocalDate` | Data de entrada na biblioteca. |

**Responsabilidades:** concentrar os dados comuns aos funcionários e permitir especializações de acordo com as suas funções.

### 4. Bibliotecario

**Tipo:** classe concreta; herda de `Funcionario`.

**Descrição:** representa o funcionário responsável pelas operações diárias da biblioteca.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `turno` | `String?` | Turno habitual do bibliotecário, quando aplicável. |

**Responsabilidades:** executar operações de gestão do catálogo, leitores, empréstimos e devoluções através dos serviços da aplicação.

### 5. Administrador

**Tipo:** classe concreta; herda de `Funcionario`.

**Descrição:** representa o funcionário com permissões administrativas sobre as contas dos restantes funcionários.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `nivelAcesso` | `String` | Identifica o nível de acesso administrativo. |

**Responsabilidades:** gerir contas de funcionários e respetivas permissões através dos serviços administrativos.

### 6. Conta

**Tipo:** classe concreta.

**Descrição:** representa as credenciais e as permissões de acesso de uma pessoa à aplicação.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `contaId` | `Long` | Identificador único da conta. |
| `email` | `String` | Endereço de email utilizado no acesso. |
| `passwordHash` | `String` | Representação protegida da palavra-passe. |
| `perfil` | `PerfilAcesso` | Perfil de acesso associado à conta. |
| `ativa` | `Boolean` | Indica se a conta pode ser utilizada. |
| `dataCriacao` | `LocalDateTime` | Data e hora de criação da conta. |

**Responsabilidades:** armazenar os dados de autenticação e o perfil que determina as permissões do utilizador. A palavra-passe nunca deverá ser guardada em texto simples.

### 7. Livro

**Tipo:** classe concreta.

**Descrição:** representa uma obra existente no catálogo da biblioteca, independentemente do número de exemplares físicos disponíveis.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `livroId` | `Long` | Identificador único do livro. |
| `titulo` | `String` | Título da obra. |
| `isbn` | `String?` | ISBN, quando disponível. |
| `anoPublicacao` | `Int?` | Ano de publicação. |
| `sinopse` | `String?` | Breve descrição do conteúdo. |
| `generoId` | `Long` | Identificador do género literário. |
| `autorIds` | `List<Long>` | Identificadores dos autores associados. |
| `ativo` | `Boolean` | Indica se o livro está ativo no catálogo. |

**Responsabilidades:** representar a obra e relacioná-la com os seus autores, género e exemplares físicos.

### 8. Autor

**Tipo:** classe concreta.

**Descrição:** representa o autor de uma ou mais obras presentes no catálogo.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `autorId` | `Long` | Identificador único do autor. |
| `nome` | `String` | Nome do autor. |
| `nacionalidade` | `String?` | Nacionalidade, quando conhecida. |

**Responsabilidades:** disponibilizar informação sobre os autores e permitir a pesquisa de livros associados a cada um.

### 9. GeneroLiterario

**Tipo:** classe concreta.

**Descrição:** representa uma categoria literária utilizada para classificar os livros.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `generoId` | `Long` | Identificador único do género. |
| `nome` | `String` | Nome do género literário. |
| `descricao` | `String?` | Descrição opcional do género. |

**Responsabilidades:** organizar o catálogo por categorias e permitir a pesquisa de livros por género.

### 10. Exemplar

**Tipo:** classe concreta.

**Descrição:** representa uma cópia física de um livro. Um livro pode estar associado a vários exemplares.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `exemplarId` | `Long` | Identificador único do exemplar. |
| `livroId` | `Long` | Identificador do livro a que pertence. |
| `codigoBarras` | `String` | Código de identificação do exemplar. |
| `estado` | `EstadoExemplar` | Estado atual do exemplar. |
| `ativo` | `Boolean` | Indica se o exemplar está ativo na biblioteca. |

**Responsabilidades:** identificar individualmente cada cópia física e permitir controlar a sua disponibilidade para empréstimo.

### 11. Emprestimo

**Tipo:** classe concreta.

**Descrição:** representa a associação entre um leitor e um exemplar durante um período de empréstimo.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `emprestimoId` | `Long` | Identificador único do empréstimo. |
| `leitorId` | `Long` | Identificador do leitor associado. |
| `exemplarId` | `Long` | Identificador do exemplar emprestado. |
| `dataEmprestimo` | `LocalDate` | Data em que o empréstimo foi realizado. |
| `dataPrevistaDevolucao` | `LocalDate` | Data prevista para a devolução. |
| `estado` | `EstadoEmprestimo` | Estado atual do empréstimo. |

**Responsabilidades:** registar o empréstimo, manter as datas relevantes e permitir verificar se está ativo, concluído ou em atraso. A data prevista de devolução corresponde à data do empréstimo acrescida de 14 dias.

### 12. Devolucao

**Tipo:** classe concreta.

**Descrição:** representa o registo da devolução de um exemplar anteriormente emprestado.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `devolucaoId` | `Long` | Identificador único da devolução. |
| `emprestimoId` | `Long` | Identificador do empréstimo concluído. |
| `dataDevolucao` | `LocalDate` | Data em que o exemplar foi devolvido. |
| `observacoes` | `String?` | Observações opcionais sobre a devolução. |

**Responsabilidades:** registar a devolução e permitir atualizar o estado do empréstimo e a disponibilidade do exemplar.

### 13. Sessao

**Tipo:** classe concreta.

**Descrição:** representa uma sessão de utilização da aplicação iniciada por uma conta autenticada.

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `sessaoId` | `String` | Identificador único da sessão. |
| `contaId` | `Long` | Identificador da conta autenticada. |
| `inicio` | `LocalDateTime` | Data e hora de início da sessão. |
| `fim` | `LocalDateTime?` | Data e hora de encerramento, quando aplicável. |

**Responsabilidades:** manter a informação necessária para identificar a conta atualmente autenticada e controlar o início e o fim da sessão.

## 4.3. Classes de persistência

Estas classes separam o acesso aos dados da lógica de negócio. Os repositórios disponibilizam operações de consulta e alteração, enquanto `JsonFileStorage` centraliza a leitura e escrita dos ficheiros.

### 14. LivroRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir os livros. |

**Responsabilidades:** guardar, consultar, atualizar e remover ou desativar livros.

### 15. ExemplarRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir os exemplares. |

**Responsabilidades:** guardar e consultar exemplares, atualizar os seus estados e localizar exemplares associados a um livro.

### 16. LeitorRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir os leitores. |

**Responsabilidades:** guardar, consultar, atualizar e desativar leitores.

### 17. FuncionarioRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir os funcionários. |

**Responsabilidades:** guardar e consultar funcionários, incluindo bibliotecários e administradores.

### 18. ContaRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir as contas. |

**Responsabilidades:** criar, consultar, atualizar e desativar contas, bem como localizar uma conta pelo email.

### 19. EmprestimoRepository

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `storage` | `JsonFileStorage` | Componente utilizado para persistir os empréstimos. |

**Responsabilidades:** guardar e consultar empréstimos, pesquisar os empréstimos de um leitor e obter os empréstimos ativos.

### 20. JsonFileStorage

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `diretorioDados` | `Path` | Localização dos ficheiros de dados da aplicação. |

**Responsabilidades:** centralizar a leitura e escrita dos dados em formato JSON. A implementação deverá utilizar uma biblioteca de serialização compatível com Kotlin.

## 4.4. Classes de serviços

Os serviços concentram as operações da aplicação e aplicam as regras de negócio. A interface gráfica deverá comunicar com estes serviços, em vez de alterar diretamente os dados guardados nos repositórios.

### 21. AutenticacaoService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `contaRepository` | `ContaRepository` | Permite consultar e validar contas. |

**Responsabilidades:** validar credenciais, iniciar sessões, terminar sessões e identificar o perfil do utilizador autenticado.

### 22. CatalogoService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `livroRepository` | `LivroRepository` | Acesso aos livros. |
| `exemplarRepository` | `ExemplarRepository` | Acesso aos exemplares. |

**Responsabilidades:** pesquisar livros por título, autor ou género, gerir o catálogo e consultar a disponibilidade dos exemplares.

### 23. LeitorService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `leitorRepository` | `LeitorRepository` | Acesso aos leitores. |
| `contaRepository` | `ContaRepository` | Criação e gestão da conta associada ao leitor. |
| `emprestimoRepository` | `EmprestimoRepository` | Consulta dos empréstimos ativos do leitor. |

**Responsabilidades:** registar, consultar, atualizar e desativar leitores, respeitando as regras de negócio relativas às contas e aos empréstimos ativos.

### 24. EmprestimoService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `emprestimoRepository` | `EmprestimoRepository` | Acesso aos empréstimos. |
| `exemplarRepository` | `ExemplarRepository` | Verificação e atualização dos exemplares. |
| `leitorRepository` | `LeitorRepository` | Validação do leitor. |

**Responsabilidades:** registar empréstimos e devoluções, verificar disponibilidade, aplicar o limite de cinco empréstimos ativos e calcular o prazo fixo de 14 dias.

### 25. ContaService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `contaRepository` | `ContaRepository` | Acesso às contas. |
| `funcionarioRepository` | `FuncionarioRepository` | Acesso aos funcionários. |

**Responsabilidades:** criar, consultar, atualizar e desativar contas de funcionários e gerir os respetivos perfis e permissões.

### 26. ConsultaService

| Atributo | Tipo Kotlin | Descrição |
|---|---|---|
| `emprestimoRepository` | `EmprestimoRepository` | Consulta dos registos de empréstimo. |
| `leitorRepository` | `LeitorRepository` | Consulta dos leitores. |

**Responsabilidades:** disponibilizar consultas de empréstimos ativos, históricos por leitor e identificação de empréstimos cuja data prevista de devolução já passou.

## 4.5. Tipos enumerados de apoio

Os seguintes tipos enumerados permitem restringir os valores aceites em determinados atributos. São elementos auxiliares da modelação e não estão incluídos na contagem das 26 classes.

| Enumeração | Valores previstos | Utilização |
|---|---|---|
| `PerfilAcesso` | `LEITOR`, `BIBLIOTECARIO`, `ADMINISTRADOR` | Define o perfil de acesso de uma conta. |
| `EstadoExemplar` | `DISPONIVEL`, `EMPRESTADO`, `INDISPONIVEL` | Representa o estado físico/operacional de um exemplar. |
| `EstadoEmprestimo` | `ATIVO`, `CONCLUIDO`, `EM_ATRASO` | Representa o estado de um empréstimo. |

Um empréstimo em atraso continua a ser um empréstimo ativo até ser registada a devolução. A implementação deverá garantir esta distinção para não permitir que um exemplar em atraso seja emprestado novamente.

## 4.6. Relações entre classes

As relações principais previstas são:

- `Pessoa` é a superclasse de `Leitor` e `Funcionario`.
- `Funcionario` é a superclasse de `Bibliotecario` e `Administrador`.
- Cada `Pessoa` está associada a uma `Conta`.
- Um `Livro` pode possuir vários `Exemplar`.
- Um `Livro` pode estar associado a vários `Autor`, e um `Autor` pode estar associado a vários livros.
- Cada `Livro` pertence a um `GeneroLiterario`.
- Um `Leitor` pode possuir vários `Emprestimo`.
- Cada `Emprestimo` está associado a um único `Exemplar`.
- Um `Emprestimo` pode originar uma `Devolucao`.
- Uma `Sessao` está associada a uma `Conta`.
- Os serviços utilizam os repositórios para executar operações sobre os dados.

As relações entre objetos deverão ser implementadas preferencialmente através de identificadores (`Long` ou `String`), evitando referências circulares na serialização JSON.

## 4.7. Aplicação dos conceitos de POO

### Encapsulamento

Os dados das classes deverão ser protegidos através de propriedades com visibilidade adequada. As alterações a informação sensível ou sujeita a regras de negócio serão realizadas através de métodos e serviços.

### Abstração

As classes `Pessoa` e `Funcionario` serão abstratas, representando conceitos gerais que não deverão ser instanciados diretamente.

### Herança

A hierarquia de pessoas permite reutilizar atributos e comportamentos comuns:

- `Leitor` herda de `Pessoa`.
- `Funcionario` herda de `Pessoa`.
- `Bibliotecario` herda de `Funcionario`.
- `Administrador` herda de `Funcionario`.

### Polimorfismo

As subclasses poderão redefinir comportamentos definidos nas respetivas superclasses. Por exemplo, um método comum de descrição do tipo de pessoa poderá apresentar resultados diferentes para leitores e funcionários.

O polimorfismo será demonstrado através de referências do tipo `Pessoa` ou `Funcionario` que possam representar objetos das respetivas subclasses.

### Separação de responsabilidades

A lógica de negócio ficará concentrada nos serviços, o acesso aos dados nos repositórios e a apresentação na interface Compose Desktop. Esta organização evita que a interface fique responsável por validar diretamente todas as regras da biblioteca.

## 4.8. Diagrama de Classes

O diagrama UML encontra-se em `diagrams/classes/diagrama-classes.md`.

O diagrama apresenta a hierarquia de herança, as principais associações entre entidades e a separação entre domínio, persistência e serviços. As tabelas deste documento constituem a descrição detalhada dos atributos e responsabilidades de cada classe.

## 4.9. Notas de implementação

A modelação é uma proposta inicial e será refinada durante a implementação. Em particular:

- A associação entre `Pessoa` e `Conta` deverá ser consistente e única.
- A criação de um leitor deverá criar também a respetiva conta.
- A conta deverá guardar apenas o hash da palavra-passe.
- O estado de disponibilidade de um exemplar deverá ser atualizado em conjunto com o registo de empréstimos e devoluções.
- A validação das regras de negócio deverá ocorrer nos serviços, e não depender apenas da interface.
- A persistência deverá guardar os dados necessários para recuperar o estado da aplicação após o seu encerramento.