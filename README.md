# Projeto Final — Introdução à Programação Orientada a Objetos

## Fases do Projeto a correr

**Fase 1 — Concluir a lógica da aplicação**
Em progresso
Já temos três serviços:
- LivroServico
- AutorServico
- GeneroLiterarioServico
Ainda vamos desenvolver serviços para:
- Exemplares;
- Empréstimos;
- Devoluções;
- Contas e sessões;
- Pessoas e funcionários, conforme as operações necessárias.
  
  Objetivo: todas as operações principais da biblioteca funcionarem sem interface gráfica.
  
  **Fase 2 — Persistência de dados**
  Por desenvolver
  Fazer com que os dados não desapareçam quando fechamos a aplicação.
- Integrar os serviços com JsonFileStorage.
- Guardar livros, autores, leitores e empréstimos.
- Carregar automaticamente os dados ao iniciar.
- Testar a leitura e escrita dos ficheiros JSON.
  
  Objetivo: a aplicação conservar os dados entre utilizações.
  
  **Fase 3 — Regras de negócio**
  Por desenvolver
  Implementar as regras que fazem uma biblioteca funcionar:
- Verificar disponibilidade de exemplares.
- Registar empréstimos.
- Registar devoluções.
- Controlar prazos e estados.
- Impedir operações inválidas.
  
  Objetivo: garantir que o sistema respeita as regras da biblioteca.
  
  **Fase 4 — Interface gráfica**
  Por desenvolver
  Aqui começa a parte visual com Compose Desktop.
- Ecrã inicial.
- Navegação lateral ou menus.
- Catálogo de livros.
- Gestão de autores e géneros.
- Gestão de leitores.
- Área de empréstimos e devoluções.
- Formulários para adicionar e editar informação.
  
  Objetivo: conseguir utilizar a aplicação visualmente, sem recorrer ao código.
  
  **Fase 5 — Testes e aperfeiçoamento**
  Por desenvolver
- Testes de integração entre serviços e armazenamento.
- Testes das regras de negócio.
- Tratamento de erros e validação de formulários.
- Melhorias de usabilidade e apresentação.
  
  Objetivo: garantir que a aplicação funciona corretamente em situações reais.
  
  **Fase 6 — Finalização**
  Por desenvolver
- Rever a estrutura do projeto.
- Atualizar documentação.
- Preparar versão executável.
- Rever o README e o GitHub.
  
  Objetivo: ter uma versão final pronta a utilizar e apresentar.







## Sobre o Projeto

Este repositório destina-se ao desenvolvimento do projeto final da unidade curricular de Introdução à Programação Orientada a Objetos (IPOO), utilizando a linguagem Kotlin.

O projeto tem como objetivo aplicar os principais conceitos de programação orientada a objetos através do desenvolvimento de um sistema funcional, composto por diferentes classes e respetivas interações.

**Dia Final do Projeto c/ Apresentação: 11 de Janeiro (c/ possibilidade de ser dia 20)**

FAZER DIAGRAMA DE SEQUENCIAS + CLASSES, deste tipo (sequências):
- Não obrigatório, mas recomendado
 
- Professor vai fazer projeto de comboios/mobilidade e código correspondente vai ser enviado para GitHub para ajudar no próprio projeto
 ------------------------------------------------

# BookFlow

**Sistema de Gestão de Bibliotecas**

Projeto desenvolvido no âmbito da unidade curricular de **Introdução à Programação Orientada a Objetos (IPOO)**, utilizando Kotlin.

## Objetivo

O BookFlow é uma aplicação desktop destinada à gestão das operações essenciais de uma biblioteca. Permite consultar o catálogo, gerir livros e leitores, controlar empréstimos e devoluções e administrar contas de funcionários.

O projeto procura aplicar os principais conceitos de programação orientada a objetos através de um sistema funcional, organizado e com persistência de dados.

## Funcionalidades previstas

- Autenticação e controlo de acesso por perfil.
- Consulta e pesquisa do catálogo por título, autor ou género.
- Gestão de livros e exemplares físicos.
- Gestão de leitores.
- Registo de empréstimos e devoluções.
- Consulta de empréstimos ativos e histórico.
- Identificação de empréstimos em atraso.
- Gestão de contas de funcionários e permissões.

## Regras principais

- Prazo de empréstimo fixo de 14 dias.
- Máximo de cinco empréstimos ativos por leitor.
- Um exemplar só pode ter um empréstimo ativo de cada vez.
- Não existem reservas, renovações ou multas.

## Tecnologias

| Tecnologia | Utilização |
|---|---|
| Kotlin | Linguagem de programação |
| Compose Desktop | Interface gráfica |
| Gradle | Gestão do projeto e dependências |
| JSON | Persistência de dados prevista |
| Git e GitHub | Versionamento e alojamento do código |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Mermaid | Diagramas na documentação |

## Organização do repositório

| Diretório / ficheiro | Conteúdo |
|---|---|
| `src/` | Código-fonte da aplicação Kotlin |
| `data/` | Ficheiros utilizados para persistência dos dados |
| `docs/` | Requisitos, enquadramento, modelação, arquitetura e testes |
| `diagrams/` | Diagramas UML do projeto |
| `README.md` | Apresentação e informação geral do projeto |

## Estado do desenvolvimento

O projeto encontra-se na fase de preparação e implementação inicial. A documentação, os requisitos e a modelação estão a ser organizados antes do desenvolvimento progressivo das classes e da interface gráfica.

## Apresentação

A apresentação final está prevista para **20 de janeiro**, com uma duração máxima aproximada de três minutos. A demonstração incidirá sobretudo no funcionamento da aplicação e na explicação dos principais elementos do código.

## Autoria

Projeto académico desenvolvido no âmbito da unidade curricular de Introdução à Programação Orientada a Objetos.

