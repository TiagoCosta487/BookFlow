# 1. Enquadramento do Projeto

## 1.1. Introdução

O BookFlow é uma aplicação desktop de gestão de bibliotecas, desenvolvida no âmbito da unidade curricular de Introdução à Programação Orientada a Objetos (IPOO). O projeto será implementado em Kotlin, utilizando Compose Desktop para a interface gráfica e Gradle para a gestão e compilação do projeto.

A aplicação pretende reunir num único sistema as operações essenciais de uma biblioteca: consulta do catálogo, gestão de livros e exemplares, registo de leitores, controlo de empréstimos e devoluções e administração das contas dos funcionários.

## 1.2. Problema a resolver

A gestão de uma biblioteca envolve o acompanhamento de livros, exemplares físicos, leitores e empréstimos. Quando estas operações são realizadas sem um sistema centralizado, torna-se mais difícil verificar a disponibilidade dos livros, acompanhar os empréstimos ativos e identificar devoluções em atraso.

O BookFlow procura simplificar estas tarefas, disponibilizando uma aplicação que organiza a informação e permite aos diferentes utilizadores executar as operações correspondentes às suas funções.

## 1.3. Objetivos

O objetivo principal consiste em desenvolver uma aplicação funcional de gestão de bibliotecas, aplicando os conceitos fundamentais da programação orientada a objetos.

Como objetivos específicos, pretende-se:

- Implementar um modelo de classes com, pelo menos, 20 classes contextualizadas e relacionadas com o problema.
- Aplicar encapsulamento, abstração, herança e polimorfismo.
- Desenvolver uma interface gráfica desktop simples e intuitiva.
- Permitir a consulta e gestão do catálogo de livros e respetivos exemplares.
- Implementar o registo e a gestão de leitores.
- Controlar empréstimos, devoluções, disponibilidade e atrasos.
- Diferenciar as funcionalidades disponíveis de acordo com o perfil do utilizador.
- Assegurar a persistência dos dados, para que a informação não se perca ao fechar a aplicação.

## 1.4. Âmbito do Sistema

O sistema contempla três perfis de utilizador:

- **Leitor:** pode consultar e pesquisar o catálogo, verificar a disponibilidade dos livros e consultar os seus empréstimos ativos e histórico.
- **Bibliotecário:** pode gerir o catálogo, os exemplares e os leitores, registar empréstimos e devoluções e consultar o histórico e os atrasos.
- **Administrador:** pode gerir as contas dos funcionários e as respetivas permissões de acesso.

As principais funcionalidades abrangidas são:

1. Autenticação e controlo de acesso por perfil.
2. Consulta e pesquisa de livros por título, autor ou género.
3. Gestão de livros e exemplares físicos.
4. Registo, consulta, atualização e desativação de leitores.
5. Registo de empréstimos e devoluções.
6. Consulta de empréstimos ativos e respetivo histórico.
7. Identificação de empréstimos em atraso.
8. Gestão de contas de funcionários e permissões.

O sistema respeita as seguintes regras de negócio:

- Um livro pode possuir vários exemplares físicos.
- Cada empréstimo tem um prazo fixo de 14 dias.
- Não são permitidas renovações.
- Um exemplar não pode estar associado a mais de um empréstimo ativo simultaneamente.
- Um leitor não pode ter mais de cinco empréstimos ativos.
- Um leitor desativado não pode realizar novos empréstimos.
- Um leitor com empréstimos ativos não pode ser desativado.
- Livros e exemplares com empréstimos ativos não podem ser desativados.

Ficam fora do âmbito do projeto as reservas, as renovações, a aplicação de multas, as notificações automáticas por email ou SMS, os empréstimos digitais e a gestão de várias bibliotecas.

## 1.5. Público-alvo

A aplicação destina-se a três grupos principais:

- **Leitores registados**, que pretendem consultar o catálogo, verificar a disponibilidade dos livros e acompanhar os seus empréstimos.
- **Bibliotecários**, responsáveis pela gestão diária do catálogo, dos leitores, dos empréstimos e das devoluções.
- **Administradores**, responsáveis pela gestão das contas dos funcionários e pelo controlo das permissões de acesso.

## 1.6. Organização do Projeto

O desenvolvimento será realizado de forma incremental, dividindo o trabalho em etapas para facilitar a implementação e a validação de cada componente.

As etapas previstas são:

1. Preparação do projeto Kotlin, Gradle e ambiente de desenvolvimento.
2. Configuração da interface gráfica com Compose Desktop.
3. Organização do código em packages, separando domínio, persistência, serviços e interface.
4. Implementação das classes fundamentais e dos mecanismos de herança e polimorfismo.
5. Desenvolvimento das funcionalidades de catálogo, leitores, empréstimos e devoluções.
6. Implementação da persistência de dados.
7. Integração da interface com a lógica da aplicação.
8. Realização de testes e preparação da demonstração final.

O código será mantido num repositório GitHub, permitindo acompanhar a evolução do projeto e preservar a documentação, os diagramas e as diferentes etapas de desenvolvimento.