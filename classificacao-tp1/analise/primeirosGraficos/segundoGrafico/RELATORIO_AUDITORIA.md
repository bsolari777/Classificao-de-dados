# Auditoria do CSV de ordenação

- Medições: 2310; configurações: 111.
- Grupos com numeração completa das repetições: 111/111.
- Medições sinalizadas para investigação: 26.
- Sequências com mudança de patamar: 6.

Nenhum valor foi removido ou corrigido. Os máximos apresentados são observados, não previsões.
Sinalização: além dos limites Q1/Q3 ± 3×AIQ e com tempo ao menos 2× diferente da mediana.
Oscilações podem envolver JVM/JIT, temperatura e atividade do sistema, mas o CSV não identifica a causa.
Vetores aleatórios possuem faixa de valores diferente das entradas ordenadas no Java original.
As três entradas são exibidas em painéis separados; não se presume que sejam equivalentes em distribuição.

## Valores máximos para 100 mil (segundos)

| Entrada | Algoritmo | Máximo (s) | Repetições |
|---|---|---:|---:|
| crescente | Selection Sort | 335,038199 | 10 |
| crescente | Heap Sort | 0,260047 | 10 |
| crescente | Merge Sort | 0,193594 | 10 |
| crescente | Bucket Sort | 0,116828 | 10 |
| crescente | Shell Sort | 0,077840 | 10 |
| crescente | Radix Sort | 0,061772 | 10 |
| crescente | Counting Sort | 0,056825 | 10 |
| crescente | Quick Sort | 0,038992 | 10 |
| crescente | Insertion Sort | 0,000721 | 10 |
| crescente | Bubble Sort | 0,000110 | 10 |
| decrescente | Bubble Sort | 359,534071 | 10 |
| decrescente | Selection Sort | 335,261037 | 10 |
| decrescente | Insertion Sort | 249,730941 | 10 |
| decrescente | Heap Sort | 0,262178 | 10 |
| decrescente | Merge Sort | 0,192794 | 10 |
| decrescente | Bucket Sort | 0,127219 | 10 |
| decrescente | Shell Sort | 0,103924 | 10 |
| decrescente | Radix Sort | 0,070855 | 10 |
| decrescente | Quick Sort | 0,040697 | 10 |
| decrescente | Counting Sort | 0,005245 | 10 |
| aleatorio | Bubble Sort | 557,056702 | 10 |
| aleatorio | Selection Sort | 335,561044 | 10 |
| aleatorio | Insertion Sort | 146,856178 | 10 |
| aleatorio | Shell Sort | 0,453982 | 10 |
| aleatorio | Heap Sort | 0,418476 | 10 |
| aleatorio | Merge Sort | 0,377439 | 10 |
| aleatorio | Quick Sort | 0,235265 | 10 |
| aleatorio | Bucket Sort | 0,139133 | 10 |
| aleatorio | Radix Sort | 0,083743 | 10 |
| aleatorio | Counting Sort | 0,044467 | 10 |

## Limitações

- Tempo máximo pode ser afetado por eventos raros; acompanhe também mediana e dispersão.
- O eixo das setas é logarítmico: setas mostram proporções entre máximos.
- As barras de 100 mil separam escalas lineares de até 1 s e acima de 1 s; não compare comprimentos entre colunas.
- No tamanho 1 milhão, Bubble/Insertion/Selection não foram executados.
- Gráficos não substituem a verificação de corretude dos algoritmos.
