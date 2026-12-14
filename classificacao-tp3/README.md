# TP3 — Autocomplete com Trie

Trabalho de **Bruno Solari e Thales Kun Sales**. O programa usa uma Trie (árvore de prefixos) para buscar palavras e sugerir até dez termos em inglês. Palavras que começam com as mesmas letras compartilham um trecho do caminho na árvore.

## Como executar

Com o JDK instalado, abra o terminal na pasta `classificacao-tp3` e execute:

```bash
cd TP3-Trie
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Execute o programa a partir de `TP3-Trie`, pois o dicionário é carregado pelo caminho relativo [dados/words.txt](TP3-Trie/dados/words.txt). O arquivo vem do repositório [English Words](https://github.com/dwyl/english-words).

## Demonstração pelo menu

| Opção | Exemplo | Resultado |
| --- | --- | --- |
| 1 — Buscar palavra | `apple` | Informa se a palavra completa está no dicionário. |
| 2 — Autocomplete | `app` | Mostra até dez palavras que começam com o prefixo. |
| 3 — Cadastrar palavra | `trieteste` | Insere uma nova entrada em memória durante a execução. |

A [Trie](TP3-Trie/src/Trie.java) remove os espaços das pontas, converte para minúsculas e aceita apenas letras de `a` a `z`. A busca segue uma letra por vez, e o campo `fimPalavra` do [nó](TP3-Trie/src/TrieNode.java) indica quando o caminho corresponde a uma palavra completa.

[Relatório](Relatorio%26UML%26Representacao/TP3%20%E2%80%93%20Autocomplete%20de%20palavras%20em%20ingl%C3%AAs%20com%20Trie.pdf) · [Diagrama UML](Relatorio%26UML%26Representacao/UMLtrie.png)
