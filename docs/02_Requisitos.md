# 2. Requisitos do Sistema

## 2.1. Objetivo

O BookFlow é uma aplicação desktop desenvolvida em Kotlin, destinada à gestão das operações de uma biblioteca.

O sistema pretende facilitar o trabalho dos funcionários, permitindo gerir o catálogo de livros, os leitores registados, os empréstimos e as devoluções. Permite também aos leitores consultar o catálogo, verificar a disponibilidade dos livros e acompanhar os seus próprios empréstimos.

## 2.2. Público-alvo

O sistema destina-se a três tipos de utilizadores:

- **Leitor:** pesquisa livros, consulta a disponibilidade dos exemplares e acompanha os seus empréstimos.
- **Bibliotecário:** gere o catálogo, os leitores, os empréstimos e as devoluções.
- **Administrador:** gere as contas dos funcionários e as respetivas permissões de acesso.

## 2.3. Requisitos funcionais

Os requisitos funcionais definem as operações que a aplicação deve permitir realizar.

| ID | Descrição | Prioridade |
|---|---|---|
| RF01 | O sistema deve autenticar os utilizadores e limitar as funcionalidades de acordo com o seu perfil. | Alta |
| RF02 | O sistema deve permitir pesquisar livros por título, autor ou género. | Alta |
| RF03 | O sistema deve mostrar quantos exemplares de cada livro estão disponíveis. | Alta |
| RF04 | O sistema deve permitir registar, atualizar e desativar livros do catálogo. | Alta |
| RF05 | O sistema deve permitir registar e desativar exemplares de cada livro. | Alta |
| RF06 | O sistema deve permitir registar, consultar, atualizar e desativar leitores, criando uma conta de acesso ao registá-los. | Alta |
| RF07 | O sistema deve permitir registar o empréstimo de um exemplar a um leitor. | Alta |
| RF08 | O sistema deve verificar a disponibilidade de exemplares antes de registar um empréstimo. | Alta |
| RF09 | O sistema deve guardar a data do empréstimo e a data prevista de devolução, calculada como a data do empréstimo mais 14 dias. | Alta |
| RF10 | O sistema deve permitir registar a devolução de um livro emprestado. | Alta |
| RF11 | O sistema deve permitir ao bibliotecário consultar os empréstimos ativos e o histórico de cada leitor. | Média |
| RF12 | O sistema deve permitir ao leitor consultar apenas os seus próprios empréstimos ativos e o seu histórico. | Média |
| RF13 | O sistema deve identificar os empréstimos que já ultrapassaram a data prevista de devolução. | Média |
| RF14 | O sistema deve permitir ao administrador criar, atualizar e desativar contas de funcionários e atribuir-lhes perfis. | Média |

## 2.4. Regras de negócio

As seguintes regras determinam as condições que devem ser respeitadas durante a utilização da aplicação.

| ID | Regra |
|---|---|
| OBS01 | Cada leitor tem a sua própria conta no sistema, criada pelo bibliotecário ao registar o leitor. |
| OBS02 | Um livro pode ter vários exemplares físicos. |
| OBS03 | O prazo de empréstimo é fixo: 14 dias, sem possibilidade de renovação. |
| OBS04 | Cada exemplar só pode estar associado a um empréstimo ativo de cada vez. |
| OBS05 | Um leitor não pode ter mais de cinco empréstimos ativos simultaneamente. |
| OBS06 | Um leitor desativado não pode realizar empréstimos e um leitor com empréstimos ativos não pode ser desativado. |
| OBS07 | Não se podem desativar livros nem exemplares que tenham empréstimos ativos. |
| OBS08 | O sistema apresenta diferentes níveis de permissão consoante o tipo de utilizador. |

## 2.5. Funcionalidades excluídas

Para manter o projeto dentro de uma dimensão adequada, foram excluídas as seguintes funcionalidades:

- Reservas de livros.
- Renovação de empréstimos.
- Gestão e cobrança de multas.
- Envio automático de notificações por email ou SMS.
- Empréstimos de livros digitais.
- Gestão de várias bibliotecas.

Estas funcionalidades não fazem parte do âmbito definido para o BookFlow.

## 2.6. Persistência de dados

A aplicação deverá garantir que os dados introduzidos pelos utilizadores permanecem disponíveis depois de encerrar e voltar a iniciar o programa.

A solução técnica proposta consiste na utilização de ficheiros JSON locais, permitindo guardar e recuperar informações relativas a:

- Livros e respetivos exemplares.
- Leitores e funcionários.
- Contas e permissões.
- Empréstimos e devoluções.

## 2.7. Requisitos técnicos e académicos

- A aplicação deve ser desenvolvida utilizando a linguagem Kotlin.
- A aplicação deve possuir uma interface gráfica desktop.
- O projeto deve conter pelo menos 20 classes contextualizadas e utilizadas.
- A estrutura do código deve demonstrar os princípios da Programação Orientada a Objetos.
- O sistema deve implementar persistência de dados.
- A aplicação deve permitir demonstrar as principais funcionalidades durante a apresentação.

## 2.8. Critérios de conclusão

O BookFlow será considerado funcionalmente concluído quando permitir:

1. Autenticar os diferentes tipos de utilizadores.
2. Gerir livros e exemplares.
3. Registar e gerir leitores.
4. Realizar empréstimos respeitando as regras de negócio.
5. Registar devoluções e atualizar a disponibilidade.
6. Consultar históricos e identificar atrasos.
7. Gerir contas e permissões de funcionários.
8. Guardar e recuperar os dados corretamente.