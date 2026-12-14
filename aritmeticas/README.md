# Expressões aritméticas compostas

Exercício de Java que representa uma expressão como um conjunto de objetos. A classe abstrata [Expression](src/Expression.java) define o método `evaluate()`. [Number](src/Number.java) representa um valor, e as quatro classes de operações recebem outras expressões como operandos. Assim, o mesmo método avalia expressões simples e aninhadas.

## Como executar

Com o JDK instalado, abra o terminal na pasta `aritmeticas`:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

O [programa de exemplo](src/Main.java) calcula cinco expressões. Uma delas é `(10 + 20) * (50 - 5)`, que imprime o resultado `1350.0`.

[Enunciado e modelo de classes](aritmeticas.md)
