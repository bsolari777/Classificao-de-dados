# Supermercado

Exercício de orientação a objetos em Java que simula um pedido de supermercado pelo terminal. O [menu](src/Main.java) permite informar os dados do cliente, escolher produtos e quantidades e selecionar uma forma de pagamento. A classe [Pedido](src/Pedido.java) confere a quantidade disponível, atualiza o estoque e soma o valor dos itens.

## Como executar

Com o JDK instalado, abra o terminal na pasta `supermercado`:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Para demonstrar, escolha **1 — Novo pedido**, use nome e CPF fictícios e adicione duas unidades de arroz. Finalize a seleção com **0** e escolha **2 — Realizar pagamento**. O programa mostra o total de R$ 50,00 e permite selecionar dinheiro, cheque, cartão ou Pix na simulação.

[Diagrama da atividade](readme.svg)
