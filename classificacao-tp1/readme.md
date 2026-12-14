# TP1 — Algoritmos de ordenação

Trabalho de **Bruno Solari e Thales Kun**. Compara dez algoritmos de ordenação em Java com vetores crescentes, decrescentes e aleatórios de mil a um milhão de elementos.

- **Por comparação** — BubbleSort, InsertionSort, SelectionSort, ShellSort, HeapSort, MergeSort e QuickSort.
- **Sem comparação de chaves** — CountingSort, RadixSort e BucketSort.

## Teste de corretude

Com o JDK instalado, execute os comandos na pasta `classificacao-tp1`:

```bash
javac -encoding UTF-8 -d out *.java
java -cp out TesteCorretude
```

O [teste](TesteCorretude.java) compara a saída dos algoritmos com `Arrays.sort()` em casos pequenos, incluindo vetores com elementos repetidos. É a forma mais rápida de demonstrar o trabalho no terminal.

## Experimento de desempenho

Depois de compilar, execute `java -cp out ExperimentoDesempenho` na mesma pasta. O [programa](ExperimentoDesempenho.java) grava os tempos de cada execução, em nanossegundos, e sobrescreve `resultados.csv`.

São feitas 30 repetições para vetores de 1.000 e 10.000 elementos e 10 repetições para 100.000 e 1.000.000. No tamanho de um milhão, a configuração pula BubbleSort, InsertionSort e SelectionSort devido ao custo desses algoritmos.

## Gráficos e relatório

Para gerar gráficos com os dados já coletados no Linux:

```bash
python3 -m venv .venv
source .venv/bin/activate
python -m pip install pandas matplotlib
python analise.py resultados_Bruno.csv
```

O [script](analise.py) aceita também o `resultados.csv` gerado em uma nova coleta. Os gráficos em PNG são salvos em `analise/`, ao lado do CSV utilizado.

[Relatório](Relatorio%26Apresentacao/Classificacao_TP1%20.pdf) · [Slides](Relatorio%26Apresentacao/TP1.pdf)
