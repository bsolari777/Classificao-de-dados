# TP2 — Algoritmos de grafos

Trabalho de **Bruno Solari e Thales Kun**. Implementa em Java nove algoritmos de grafos com lista e matriz de adjacência. O experimento compara o desempenho de Bellman-Ford e Dijkstra nas duas representações.

## Como executar

Use um **JDK 11 ou superior** e abra o terminal na pasta `classificacao-tp2`. No Linux:

```bash
bash compilar.sh
bash executar.sh
```

No menu, as opções **6** (Bellman-Ford) e **7** (Dijkstra) exibem exemplos nas duas representações. A opção **14** roda as verificações automáticas.

Também é possível executar pelo terminal:

```bash
bash executar.sh testes
bash executar.sh exemplos
bash executar.sh executar BF dados/sample500-249500.gr MA
bash executar.sh executar FF dados/sample100-1980.gr LA 1 100
```

No Windows, use `compilar.bat` e `executar.bat` com os mesmos argumentos. Em uma IDE, configure `src/` como pasta de fontes, `app.Main` como classe principal e `classificacao-tp2` como diretório de trabalho.

Siglas aceitas na linha de comando: `BFS DFS TOPO KRUSKAL PRIM BF DIJKSTRA FW FF`.

[Relatório](Relatorio%26Apresentacao/relatorio_TP2.pdf) · [Slides](Relatorio%26Apresentacao/TP2_apresentacao.pdf)

## Menu

Cada item mostra **o algoritmo, o grafo de entrada (lista e matriz de adjacência), o resultado e o
tempo de execução** (1ª execução + média de até 30 execuções após aquecimento).

| Opção | O que faz |
|---|---|
| 1–9 | Um algoritmo sobre o grafo de exemplo dos slides/CLRS (BF e Dijkstra rodam em LA **e** MA) |
| 10 | Todos os exemplos |
| 11 | Um algoritmo sobre um arquivo `.gr`, escolhendo LA ou MA |
| 12 | Comparação rápida LA × MA (BF e Dijkstra) em um arquivo |
| 13 | Experimento completo → CSVs |
| 14 | Testes automáticos |
| 15 | Exporta os grafos de exemplo para Graphviz (`.dot`) |
| R / D | Força LA ou MA nos exemplos / muda a pasta dos `.gr` |

## Estrutura

```
src/grafo/        modelo UML: GraphType, IGraph, Vertex, Edge, AdjListGraph, AdjMatrixGraph
                  + ArquivoGr (leitor .gr), Representacao (LA/MA), Grafos (impressão, densidade, .dot)
src/algoritmos/   uma classe por algoritmo + estruturas auxiliares
src/app/          Main (menu/CLI), Algoritmo (catálogo), Exemplos (grafos dos slides), Testes, Cronometro
src/experimento/  Experimento (gera tempos.csv, memoria.csv, grafos.csv, ambiente.txt)
analise/          analisar_resultados.py
dados/            os 15 arquivos .gr do GTgraph-random
```

| Algoritmo | Classe | Grafo exigido | Repr. de aula | Complexidade |
|---|---|---|---|---|
| Busca em largura | `BuscaEmLargura` | qualquer | LA | O(V+E) |
| Busca em profundidade (+ classificação T/B/F/C) | `BuscaEmProfundidade` | qualquer | LA | Θ(V+E) |
| Ordenação topológica | `OrdenacaoTopologica` | dirigido acíclico | LA | Θ(V+E) |
| AGM Kruskal | `Kruskal` (+ `ConjuntosDisjuntos`) | não-dirigido ponderado | LA | O(E lg V) |
| AGM Prim | `Prim` (+ `FilaPrioridadeMinima`) | não-dirigido ponderado | LA | O(E lg V) |
| Bellman-Ford | `BellmanFord` | dirigido ponderado | LA **e** MA | O(VE) LA / O(V³) MA |
| Dijkstra | `Dijkstra` (+ `FilaPrioridadeMinima`) | dirigido, pesos ≥ 0 | LA **e** MA | O((V+E) lg V) LA / O(V² + E lg V) MA |
| Floyd-Warshall (+ predecessores e IMPRIME-CAMINHO) | `FloydWarshall` | dirigido ponderado | MA | Θ(V³) |
| Ford-Fulkerson (BFS = Edmonds-Karp, ou DFS) | `FordFulkerson` | dirigido (peso = capacidade) | MA | O(VE²) com BFS |

Todos os algoritmos recebem `IGraph`, então rodam nas duas representações. Os comentários no código
numeram as linhas conforme os pseudocódigos dos slides.

## Decisões de implementação

1. **Arestas paralelas nos `.gr`.** O GTgraph-random sorteia arestas com reposição, então os arquivos
   repetem pares (u, v): o `sample500-249500.gr` tem 91.700 repetições. Como a matriz só guarda uma
   aresta por par, o leitor **funde as paralelas mantendo o menor peso** (a única que importa para
   caminhos mínimos). Assim LA e MA representam exatamente o mesmo grafo. Consequência: a densidade
   efetiva é menor que a nominal e satura em ≈ 0,63 (≈ 1 − 1/e, típico de sorteio com reposição):

   | D nominal | 0,2 | 0,4 | 0,6 | 0,8 | 1,0 |
   |---|---|---|---|---|---|
   | D efetiva (V=500) | 0,181 | 0,329 | 0,451 | 0,550 | 0,632 |

   O `grafos.csv` traz |E| declarado, |E| efetivo e as duas densidades de cada arquivo.
2. **`adj(u)` na matriz** devolve uma visão (sem cópia) da linha u; percorrê-la custa Θ(V), como
   `for v = 1..|V|: if A[u][v] ≠ NIL`. Na lista, `adj(u)` custa Θ(grau(u)). É essa a diferença que o
   experimento mede.
3. **Bellman-Ford** percorre "cada aresta de G.E" pela própria representação (para cada u, Adj[u]) e faz
   sempre |V|−1 passagens, como no pseudocódigo. A versão com parada antecipada existe
   (`BellmanFord.executar(g, s, true)`), mas não é usada no experimento.
4. **Grafo simples:** inserir de novo uma aresta existente substitui o peso (igual em LA e MA).
5. **Ford-Fulkerson** guarda capacidades e fluxos em matrizes; a capacidade residual
   cf(u,v) = c(u,v) − f(u,v) + f(v,u) equivale às linhas 6–8 do pseudocódigo e também funciona com
   arestas antiparalelas (comuns nos grafos aleatórios), sem precisar da transformação com vértice v'.
6. Vértices dos `.gr` são numerados de 1 a n; internamente são 0..n−1, e o rótulo guarda a numeração
   original (é ela que aparece na tela). Nos experimentos, origem = vértice 1.

## Experimento

No Linux, após compilar, gere as medições e analise os CSVs com Python 3:

```bash
bash executar.sh experimento --execucoes 30 --aquecimento 3 --saida resultados
python3 -m venv .venv
source .venv/bin/activate
python -m pip install numpy pandas matplotlib scipy
python analise/analisar_resultados.py resultados
```

O comando `experimento` (também acessível pela opção 13 do menu) funciona assim: para cada um dos 15 arquivos constrói LA e MA (medindo a memória de cada
uma), confere que BF e Dijkstra produzem as mesmas distâncias em LA e MA, faz um aquecimento global do
JIT (~3 s) + `--aquecimento` rodadas descartadas por arquivo e depois `--execucoes` rodadas medidas
(≥ 10). Em cada rodada as 4 combinações algoritmo × representação rodam em ordem aleatória (semente
fixa `--semente`). Tempo medido com `System.nanoTime()`, só do algoritmo (sem leitura do arquivo).
Leva cerca de 3 minutos com 30 execuções. Feche outros programas durante a coleta.

Saídas em `resultados/`: `tempos.csv` (uma linha por execução), `memoria.csv`, `grafos.csv` e
`ambiente.txt` (Java, SO, CPUs e parâmetros, para a seção de metodologia).

`analise/analisar_resultados.py resultados` gera em `resultados/analise/`:
- `boxplot_bellman_ford` e `boxplot_dijkstra` (.png): tempos por |V| e densidade, LA × MA;
- `boxplot_hipotese_*`: grupos Ɛ-LA, Ɛ-MA, Ɗ-LA, Ɗ-MA;
- `memoria`: memória da estrutura em LA × MA;
- `tabela_resumo.tex`: tabela pronta para o LaTeX/Overleaf; `resumo.csv`;
- `testes_hipotese.txt/.csv`: Fator A (LA × MA) e Fator B (Ɛ × Ɗ) com t de Welch, Mann-Whitney U,
  Shapiro-Wilk e ANOVA de dois fatores, com a conclusão sobre H0' e H0''.

Por padrão **Ɛ = densidades 0,2 e 0,4** e **Ɗ = 0,8 e 1,0** (0,6 aparece só nos boxplots gerais).
Para outra divisão: `--esparso 0.2 --denso 1.0`.
