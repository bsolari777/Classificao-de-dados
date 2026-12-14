# TP3 - Autocomplete com Trie

Trabalho Prático 3 da disciplina de Algoritmos e Classificação de Dados, do curso de Engenharia de Computação da UNIPAMPA.

## Objetivo

Desenvolver um sistema de busca e autocomplete de palavras em inglês utilizando a estrutura de dados Trie (árvore de prefixos). A estrutura permite compartilhar os prefixos das palavras e realizar buscas sem percorrer todo o dicionário.

## Funcionalidades

- Carregamento de palavras a partir de um arquivo `.txt`;
- Busca de palavras no dicionário;
- Autocomplete com até 10 sugestões a partir de um prefixo;
- Cadastro de novas palavras;
- Validação das entradas.

As novas palavras cadastradas ficam armazenadas na memória durante a execução do programa.

## Como executar

É necessário ter o JDK instalado. A partir da pasta `TP3-Trie`, execute os comandos:

```bash
javac src/*.java
java -cp src Main
```

## Base de palavras

O dicionário utilizado é o arquivo `words_alpha.txt`, disponibilizado pelo repositório [English Words](https://github.com/dwyl/english-words), renomeado para `words.txt` no projeto. A implementação trabalha com as 26 letras do alfabeto inglês.
