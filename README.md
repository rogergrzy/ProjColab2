# 📊 ProjColab2 — Biblioteca de Grafos em Java

Implementação em Java de uma biblioteca para manipulação e análise de grafos, com suporte a leitura/escrita no formato **Pajek (.net)**, geração aleatória de grafos e algoritmos clássicos de teoria dos grafos.

## 🗂️ Estrutura do Projeto

```
ProjColab2/
├── src/
│   ├── Aresta.java            # Representa uma aresta (origem, destino, peso)
│   ├── Vertice.java           # Representa um vértice (id, rótulo)
│   ├── Grafo.java             # Classe principal com todos os algoritmos
│   ├── RedeSocialApp.java     # Aplicação de rede social usando o grafo
│   ├── TesteGrafo.java        # Testes e demonstrações
│   ├── exemplo_rede_social.net
│   └── rede_social.net
├── exemplo_pajek.net
├── exemplo_rede.net
├── grafo_medio.net
├── rede_social.net
└── teste_grafo.net
```

## ✨ Funcionalidades

- **Leitura e escrita** de grafos no formato Pajek (`.net`)
- **Grafos direcionados e não-direcionados**
- **Verificações estruturais:**
  - Conectividade (`isConexo`)
  - Ciclos (`isCiclico`) — com DFS para ambos os tipos de grafo
  - Euleriano (`isEuleriano`) — verifica graus de entrada/saída
  - Componentes conectados (`obterComponentes`)
- **Algoritmos de caminho:**
  - Dijkstra para distâncias mínimas
- **Métricas de centralidade:**
  - Centralidade de Proximidade (*Closeness Centrality*)
  - Centralidade de Intermediação (*Betweenness Centrality*)
- **Geração aleatória** de grafos (com opção de garantir conectividade via árvore geradora)

## 🚀 Como usar

### Pré-requisitos

- Java 11 ou superior
- IDE (IntelliJ IDEA, Eclipse) ou `javac` via terminal

### Compilar e executar

```bash
# Compilar todos os arquivos na pasta src/
javac src/*.java

# Executar a aplicação de rede social
java -cp src RedeSocialApp

# Executar os testes
java -cp src TesteGrafo
```

### Exemplo de uso da biblioteca

```java
// Criar um grafo não-direcionado
Grafo g = new Grafo(false);
g.adicionarVertice(1, "Alice");
g.adicionarVertice(2, "Bob");
g.adicionarAresta(1, 2, 5.0);

// Verificar propriedades
System.out.println(g.isConexo());     // true
System.out.println(g.isEuleriano());  // false

// Calcular centralidade de proximidade
Map<Integer, Double> centralidade = g.calcularCentralidadeProximidade();

// Salvar no formato Pajek
g.gravarArquivo("meu_grafo.net");

// Carregar de arquivo
Grafo carregado = Grafo.carregarArquivo("meu_grafo.net");

// Gerar grafo aleatório conexo com 10 vértices e 15 arestas
Grafo aleatorio = Grafo.gerarGrafoAleatorio(10, 15, true);
aleatorio.imprimirInformacoes();
```

### Formato Pajek (.net)

O projeto utiliza o formato Pajek para persistência dos grafos:

```
*Vertices 3
1 "Alice"
2 "Bob"
3 "Carlos"
*Edges
1 2 5.0
2 3 3.0
```

## 🧠 Algoritmos Implementados

| Algoritmo | Complexidade | Descrição |
|-----------|-------------|-----------|
| DFS (conectividade) | O(V + E) | Verifica se o grafo é conexo |
| DFS (ciclos) | O(V + E) | Detecta ciclos em grafos direcionados e não-direcionados |
| Dijkstra | O((V + E) log V) | Menor caminho entre vértices com pesos |
| Closeness Centrality | O(V · (V + E) log V) | Proximidade média de um vértice a todos os outros |
| Betweenness Centrality | O(V · (V + E) log V) | Frequência com que um vértice aparece em caminhos mínimos |
| Árvore Geradora (geração) | O(V) | Garante conectividade no grafo aleatório |

## 📁 Arquivos de Exemplo

| Arquivo | Descrição |
|---------|-----------|
| `exemplo_pajek.net` | Grafo simples no formato Pajek |
| `grafo_medio.net` | Grafo de tamanho médio para testes |
| `rede_social.net` | Rede social modelada como grafo |
| `teste_grafo.net` | Grafo utilizado nos testes unitários |

## 🏫 Contexto Acadêmico

Projeto desenvolvido como trabalho colaborativo para a disciplina de **Teoria dos Grafos** na UFPR. O objetivo é explorar estruturas de grafos e aplicar algoritmos clássicos em um contexto prático, como a modelagem de redes sociais.

---

> Desenvolvido por [@rogergrzy](https://github.com/rogergrzy)
