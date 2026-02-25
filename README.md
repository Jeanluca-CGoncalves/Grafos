# Projeto e Análise de Algoritmos: Grafos

Este repositório contém a implementação do Trabalho Prático 2 da disciplina de Projeto e Análise de Algoritmos. O sistema foi desenvolvido para carregar grafos a partir de arquivos de texto e executar algoritmos clássicos de travessia, caminhos mínimos e fluxos, permitindo ao usuário escolher a estrutura computacional de armazenamento.

## ⚙️ Estruturas Computacionais Suportadas
O sistema permite que o usuário escolha qual estrutura de dados será utilizada para armazenar o grafo em memória:
* **Matriz de Adjacência:** Representação $V \times V$ onde as células indicam a existência (e o peso) das arestas.
* **Matriz de Incidência:** Representação $V \times E$ relacionando vértices e arestas.
* **Lista de Adjacência:** Estrutura otimizada para memória, armazenando apenas os vizinhos de cada vértice.

## 🚀 Algoritmos Implementados

O programa interativo solicita ao usuário a execução dos seguintes algoritmos:

### 1. Busca em Profundidade (DFS - Depth-First Search)
* **Entrada:** Vértice inicial.
* **Saída:** * Tempos de descoberta ($d$) e finalização ($f$) para cada vértice.
  * Classificação de todas as arestas em: arestas de árvore, arestas de retorno (back edges), arestas de avanço (forward edges) e arestas de cruzamento (cross edges).

### 2. Busca em Largura (BFS - Breadth-First Search)
* **Entrada:** Vértice inicial.
* **Saída:** Tempo de descoberta ($d$) e o identificador do vértice pai ($\pi$) de cada nó visitado.

### 3. Árvore Geradora Mínima (AGM / MST)
* **Entrada:** Vértice inicial.
* **Saída:** Lista de arestas que compõem a Árvore Geradora Mínima do grafo conectado.

### 4. Caminho Mínimo (Shortest Path)
* **Entrada:** Vértice de origem ($s$) e vértice de destino ($t$).
* **Saída:** Lista de arestas que formam a rota de menor custo entre $s$ e $t$.

### 5. Fluxo Máximo (Max Flow)
* **Descrição:** Algoritmo executado em grafos ponderados orientados para determinar a capacidade máxima de fluxo que pode transitar de uma fonte até um sorvedouro.

## 📂 Formato de Entrada
O carregamento inicial do grafo é feito a partir de um arquivo de texto `.txt` especificado pelo usuário, seguindo o padrão de formatação demonstrado no arquivo `Teste.txt` fornecido na especificação do projeto.
