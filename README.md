# 📚 Sistema de Biblioteca em Java

Sistema de gerenciamento de biblioteca desenvolvido em **Java**, com foco na prática de **Programação Orientada a Objetos (POO)**, encapsulamento, relacionamento entre objetos, validação de entradas e organização de responsabilidades.

## 🎯 Objetivo

O projeto simula o funcionamento básico de uma biblioteca, permitindo cadastrar livros e usuários e controlar o empréstimo e a devolução dos livros.

O principal objetivo foi desenvolver a capacidade de modelar um problema utilizando classes e objetos, separando as responsabilidades de cada parte do sistema.

## ⚙️ Funcionalidades

* Cadastrar livros
* Cadastrar usuários
* Listar todos os livros
* Listar livros disponíveis
* Listar livros emprestados
* Realizar empréstimos
* Realizar devoluções
* Validar usuários e livros existentes
* Impedir o empréstimo de livros já emprestados
* Verificar se um usuário possui determinado livro antes da devolução
* Validar entradas fornecidas pelo usuário

## 🏗️ Estrutura do projeto

O sistema é dividido principalmente em três classes:

### `Livro`

Representa um livro da biblioteca.

Responsabilidades:

* Armazenar título, autor e ano
* Controlar o estado de empréstimo
* Realizar empréstimo
* Realizar devolução

Principais atributos:

```java
private String titulo;
private String autor;
private int ano;
private boolean emprestado;
```

### `Usuario`

Representa um usuário da biblioteca.

Responsabilidades:

* Armazenar o nome do usuário
* Manter os livros atualmente emprestados
* Adicionar livros aos seus empréstimos
* Remover livros após devolução

Cada usuário possui uma lista própria de livros:

```java
private ArrayList<Livro> livrosEmprestados;
```

### `Biblioteca`

Responsável pelo gerenciamento geral do sistema.

Mantém as listas de:

```java
private ArrayList<Livro> livros;
private ArrayList<Usuario> usuarios;
```

Responsabilidades:

* Cadastrar livros
* Cadastrar usuários
* Buscar livros
* Buscar usuários
* Coordenar empréstimos
* Coordenar devoluções
* Listar livros conforme seu estado

### `Main`

Responsável pela interação com o usuário através do terminal.

Responsabilidades:

* Exibir o menu
* Coletar entradas
* Validar entradas
* Chamar os métodos da `Biblioteca`

## 🧠 Conceitos praticados

Este projeto foi desenvolvido para praticar conceitos fundamentais de Java e POO:

* Classes e objetos
* Encapsulamento
* Construtores
* Atributos e métodos
* `private`
* Getters e setters
* Referência `this`
* Referências de objetos
* `null`
* `ArrayList`
* Relacionamento entre objetos
* Métodos auxiliares
* Separação de responsabilidades
* Validação de dados
* `try/catch`
* `NumberFormatException`
* Expressões regulares
* `equalsIgnoreCase()`
* `switch`
* Loops de validação

## 🔄 Fluxo de empréstimo

O processo de empréstimo segue aproximadamente:

```text
Usuário informa livro e usuário
            ↓
Biblioteca busca o livro
            ↓
Biblioteca busca o usuário
            ↓
Verifica se ambos existem
            ↓
Verifica disponibilidade do livro
            ↓
Usuario adiciona o livro
            ↓
Livro altera seu estado para emprestado
```

## 🔄 Fluxo de devolução

```text
Usuário informa livro e usuário
            ↓
Biblioteca busca o livro
            ↓
Biblioteca busca o usuário
            ↓
Verifica se o usuário possui o livro
            ↓
Livro altera seu estado para disponível
            ↓
Livro é removido da lista do usuário
```

## ▶️ Como executar

É necessário ter o **Java JDK** instalado.

Compile os arquivos:

```bash
javac *.java
```

Execute:

```bash
java Main
```

## 📌 Exemplo de menu

```text
======== Biblioteca ========

1 - Cadastrar livro
2 - Cadastrar usuário
3 - Listar livros
4 - Emprestar livro
5 - Devolver livro
6 - Livros disponíveis
7 - Livros emprestados
0 - Sair
```

## 🚀 Próximos passos

Possíveis melhorias futuras:

* Impedir cadastro de livros duplicados
* Impedir cadastro de usuários duplicados
* Adicionar limite de livros por usuário
* Adicionar identificação única para usuários
* Persistir dados em arquivos ou banco de dados
* Criar testes automatizados
* Transformar o sistema em uma API REST com Spring Boot

## 👨‍💻 Sobre o projeto

Projeto desenvolvido como exercício prático de **Java e Programação Orientada a Objetos**, com foco em aprender a transformar requisitos de um sistema em classes, objetos, responsabilidades e regras de negócio.
