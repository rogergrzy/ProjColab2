import java.io.*;
import java.util.*;

public class Grafo {
    private Map<Integer, Vertice> vertices;
    private List<Aresta> arestas;
    private boolean direcionado;
    
    public Grafo(boolean direcionado) {
        this.vertices = new HashMap<>();        // busca O(1)
        this.arestas = new ArrayList<>();       
        this.direcionado = direcionado;
    }

    public void adicionarVertice(int id, String rotulo) {
        vertices.put(id, new Vertice(id, rotulo));
    }
    
    public void adicionarAresta(int origem, int destino, double peso) {
        arestas.add(new Aresta(origem, destino, peso));
    }
    
    public void gravarArquivo(String nomeArquivo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            writer.write("*Vertices " + vertices.size() + "\n");
            // Loop vertices
            for (Vertice v : vertices.values()) {
                writer.write(v.toString() + "\n");
            }
            if (direcionado) {
                writer.write("*Arcs\n");
            } else {
                writer.write("*Edges\n");
            }
            // Loop arestas
            for (Aresta a : arestas) {
                writer.write(a.toString() + "\n");
            }
        }
        System.out.println("Grafo gravado em: " + nomeArquivo);
    }
    
    /*
    Grava o arquivo da seguinte forma:

    *Vertices (n de vertices)
        - cada vertice: id nome
    *Arcs (para direcionados)
    ou
    *Edges
        - cada aresta: origem destino peso
    */


    public static Grafo carregarArquivo(String nomeArquivo) throws IOException {
        Grafo grafo = null;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            boolean lendoVertices = false;
            boolean lendoArestas = false;
            boolean direcionado = false;
            
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.startsWith("*Vertices")) {
                    lendoVertices = true;
                    lendoArestas = false;
                    if (grafo == null) {
                        grafo = new Grafo(false);
                    }
                } else if (linha.startsWith("*Arcs")) {
                    lendoVertices = false;
                    lendoArestas = true;
                    direcionado = true;
                    if (grafo == null) {
                        grafo = new Grafo(true);
                    } else {
                        grafo.direcionado = true;
                    }
                } else if (linha.startsWith("*Edges")) {
                    lendoVertices = false;
                    lendoArestas = true;
                    if (grafo == null) {
                        grafo = new Grafo(false);
                    }
                } else if (lendoVertices && !linha.isEmpty()) {
                    // Parse vértice: id "rotulo"
                    String[] partes = linha.split("\"");
                    int id = Integer.parseInt(partes[0].trim());
                    String rotulo = partes.length > 1 ? partes[1] : "Vertice " + id;
                    grafo.adicionarVertice(id, rotulo);
                } else if (lendoArestas && !linha.isEmpty()) {
                    // Parse aresta: origem destino peso
                    String[] partes = linha.split("\\s+");
                    int origem = Integer.parseInt(partes[0]);
                    int destino = Integer.parseInt(partes[1]);
                    double peso = partes.length > 2 ? Double.parseDouble(partes[2]) : 1.0;
                    grafo.adicionarAresta(origem, destino, peso);
                }
            }
        }
        System.out.println("Grafo carregado de: " + nomeArquivo);
        return grafo;
    }


    private Map<Integer, List<Integer>> construirListaAdjacencias() {
        Map<Integer, List<Integer>> adjacencias = new HashMap<>();
        
        // inicializa uma lista para cada vértice
        for (int id : vertices.keySet()) {
            adjacencias.put(id, new ArrayList<>());
        }
        
        // percorre e adiciona as adjacencias
        for (Aresta a : arestas) {
            adjacencias.get(a.getOrigem()).add(a.getDestino());
            if (!direcionado) {
                adjacencias.get(a.getDestino()).add(a.getOrigem());
            }
        }
        
        return adjacencias;
    }
    
    public boolean isConexo() {
        if (vertices.isEmpty()) return true;
        
        Map<Integer, List<Integer>> adjacencias = construirListaAdjacencias();
        Set<Integer> visitados = new HashSet<>();
        
        int inicio = vertices.keySet().iterator().next();
        
        // DFS
        dfs(inicio, adjacencias, visitados);
        // se visitou todos os vértices, é conexo
        return visitados.size() == vertices.size();
    }

    private void dfs(int vertice, Map<Integer, List<Integer>> adjacencias, Set<Integer> visitados) {
        visitados.add(vertice);
        
        for (int vizinho : adjacencias.get(vertice)) {
            if (!visitados.contains(vizinho)) {
                dfs(vizinho, adjacencias, visitados);
            }
        }
    }
    

    public List<Set<Integer>> obterComponentes() {
        List<Set<Integer>> componentes = new ArrayList<>();
        Map<Integer, List<Integer>> adjacencias = construirListaAdjacencias();
        Set<Integer> visitados = new HashSet<>();
        
        for (int vertice : vertices.keySet()) {
            if (!visitados.contains(vertice)) {
                Set<Integer> componente = new HashSet<>();
                dfs(vertice, adjacencias, componente, visitados);
                componentes.add(componente);
            }
        }
        
        return componentes;
    }
    
    private void dfs(int vertice, Map<Integer, List<Integer>> adjacencias, 
                     Set<Integer> componente, Set<Integer> visitados) {
        visitados.add(vertice);
        componente.add(vertice);
        
        for (int vizinho : adjacencias.get(vertice)) {
            if (!visitados.contains(vizinho)) {
                dfs(vizinho, adjacencias, componente, visitados);
            }
        }
    }
    
    public boolean isEuleriano() {
        if (!isConexo()) return false;
        
        Map<Integer, Integer> graus = new HashMap<>();
        
        if (direcionado) {
            Map<Integer, Integer> grausEntrada = new HashMap<>();
            Map<Integer, Integer> grausSaida = new HashMap<>();
            
            for (int id : vertices.keySet()) {
                grausEntrada.put(id, 0);
                grausSaida.put(id, 0);
            }
            
            for (Aresta a : arestas) {
                grausSaida.put(a.getOrigem(), grausSaida.get(a.getOrigem()) + 1);
                grausEntrada.put(a.getDestino(), grausEntrada.get(a.getDestino()) + 1);
            }
            
            for (int id : vertices.keySet()) {
                if (!grausEntrada.get(id).equals(grausSaida.get(id))) {
                    return false;
                }
            }
        } else {
            for (int id : vertices.keySet()) {
                graus.put(id, 0);
            }
            
            for (Aresta a : arestas) {
                graus.put(a.getOrigem(), graus.get(a.getOrigem()) + 1);
                graus.put(a.getDestino(), graus.get(a.getDestino()) + 1);
            }
            
            for (int grau : graus.values()) {
                if (grau % 2 != 0) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    public boolean isCiclico() {
        if (direcionado) {
            return isCiclicoDirecionado();
        } else {
            return isCiclicoNaoDirecionado();
        }
    }
    
    /**
     * Verifica se grafo direcionado tem ciclo usando DFS
     */
    private boolean isCiclicoDirecionado() {
        Map<Integer, List<Integer>> adjacencias = construirListaAdjacencias();
        Set<Integer> visitados = new HashSet<>();
        Set<Integer> pilhaRecursao = new HashSet<>();
        
        for (int vertice : vertices.keySet()) {
            if (!visitados.contains(vertice)) {
                if (detectarCicloDirecionado(vertice, adjacencias, visitados, pilhaRecursao)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * DFS para detectar ciclo em grafo direcionado
     */
    private boolean detectarCicloDirecionado(int vertice, Map<Integer, List<Integer>> adjacencias,
                                              Set<Integer> visitados, Set<Integer> pilhaRecursao) {
        visitados.add(vertice);
        pilhaRecursao.add(vertice);
        
        for (int vizinho : adjacencias.get(vertice)) {
            if (!visitados.contains(vizinho)) {
                if (detectarCicloDirecionado(vizinho, adjacencias, visitados, pilhaRecursao)) {
                    return true;
                }
            } else if (pilhaRecursao.contains(vizinho)) {
                return true;
            }
        }
        
        pilhaRecursao.remove(vertice);
        return false;
    }
    
    /**
     * Verifica se grafo não-direcionado tem ciclo usando DFS
     */
    private boolean isCiclicoNaoDirecionado() {
        Map<Integer, List<Integer>> adjacencias = construirListaAdjacencias();
        Set<Integer> visitados = new HashSet<>();
        
        for (int vertice : vertices.keySet()) {
            if (!visitados.contains(vertice)) {
                if (detectarCicloNaoDirecionado(vertice, -1, adjacencias, visitados)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * DFS para detectar ciclo em grafo não-direcionado
     */
    private boolean detectarCicloNaoDirecionado(int vertice, int pai, 
                                                 Map<Integer, List<Integer>> adjacencias,
                                                 Set<Integer> visitados) {
        visitados.add(vertice);
        
        for (int vizinho : adjacencias.get(vertice)) {
            if (!visitados.contains(vizinho)) {
                if (detectarCicloNaoDirecionado(vizinho, vertice, adjacencias, visitados)) {
                    return true;
                }
            } else if (vizinho != pai) {
                return true;
            }
        }
        
        return false;
    }
    
    private Map<Integer, Double> dijkstra(int origem) {
        Map<Integer, Double> distancias = new HashMap<>();
        PriorityQueue<Par> fila = new PriorityQueue<>(Comparator.comparingDouble(p -> p.distancia));
        Set<Integer> visitados = new HashSet<>();
        
        // distancias
        for (int id : vertices.keySet()) {
            distancias.put(id, Double.POSITIVE_INFINITY);
        }
        distancias.put(origem, 0.0);
        fila.offer(new Par(origem, 0.0));
        
        Map<Integer, List<Par>> adjacenciasPonderadas = new HashMap<>();
        // mapa de adjacencias com peso
        for (int id : vertices.keySet()) {
            adjacenciasPonderadas.put(id, new ArrayList<>());
        }
        
        for (Aresta a : arestas) {
            adjacenciasPonderadas.get(a.getOrigem()).add(new Par(a.getDestino(), a.getPeso()));
            if (!direcionado) {
                adjacenciasPonderadas.get(a.getDestino()).add(new Par(a.getOrigem(), a.getPeso()));
            }
        }
        
        while (!fila.isEmpty()) {
            Par atual = fila.poll();
            int vertice = atual.vertice;
            
            if (visitados.contains(vertice)) continue;
            visitados.add(vertice);
            
            for (Par vizinho : adjacenciasPonderadas.get(vertice)) {
                double novaDistancia = distancias.get(vertice) + vizinho.distancia;
                
                if (novaDistancia < distancias.get(vizinho.vertice)) {
                    distancias.put(vizinho.vertice, novaDistancia);
                    fila.offer(new Par(vizinho.vertice, novaDistancia));
                }
            }
        }
        
        return distancias;
    }
    
    
    public Map<Integer, Double> calcularCentralidadeProximidade() {
        Map<Integer, Double> centralidades = new HashMap<>();
        int n = vertices.size();
        
        for (int vertice : vertices.keySet()) {
            Map<Integer, Double> distancias = dijkstra(vertice);
            double somaDistancias = 0.0;
            int alcancaveis = 0;
            
            for (Map.Entry<Integer, Double> entry : distancias.entrySet()) {
                if (entry.getKey() != vertice && !entry.getValue().isInfinite()) {
                    somaDistancias += entry.getValue();
                    alcancaveis++;
                }
            }
            
            if (somaDistancias > 0 && alcancaveis > 0) {
                centralidades.put(vertice, (double) alcancaveis / somaDistancias);
            } else {
                centralidades.put(vertice, 0.0);
            }
        }
        
        return centralidades;
    }
    
    public Map<Integer, Double> calcularCentralidadeIntermediacao() {
        Map<Integer, Double> centralidades = new HashMap<>();
        
        // Inicializar todas as centralidades com 0
        for (int vertice : vertices.keySet()) {
            centralidades.put(vertice, 0.0);
        }
        
        // Para cada par de vértices (s, t)
        for (int s : vertices.keySet()) {
            // Calcular menores caminhos de s para todos os outros
            Map<Integer, Double> distancias = new HashMap<>();
            Map<Integer, Integer> numCaminhos = new HashMap<>();
            Map<Integer, List<Integer>> predecessores = new HashMap<>();
            
            for (int v : vertices.keySet()) {
                distancias.put(v, Double.POSITIVE_INFINITY);
                numCaminhos.put(v, 0);
                predecessores.put(v, new ArrayList<>());
            }
            
            distancias.put(s, 0.0);
            numCaminhos.put(s, 1);
            
            PriorityQueue<Par> fila = new PriorityQueue<>(Comparator.comparingDouble(p -> p.distancia));
            fila.offer(new Par(s, 0.0));
            
            Map<Integer, List<Par>> adjacenciasPonderadas = new HashMap<>();
            for (int id : vertices.keySet()) {
                adjacenciasPonderadas.put(id, new ArrayList<>());
            }
            
            for (Aresta a : arestas) {
                adjacenciasPonderadas.get(a.getOrigem()).add(new Par(a.getDestino(), a.getPeso()));
                if (!direcionado) {
                    adjacenciasPonderadas.get(a.getDestino()).add(new Par(a.getOrigem(), a.getPeso()));
                }
            }
            
            while (!fila.isEmpty()) {
                Par atual = fila.poll();
                int v = atual.vertice;
                
                if (atual.distancia > distancias.get(v)) continue;
                
                for (Par vizinho : adjacenciasPonderadas.get(v)) {
                    int w = vizinho.vertice;
                    double novaDistancia = distancias.get(v) + vizinho.distancia;
                    
                    if (novaDistancia < distancias.get(w)) {
                        distancias.put(w, novaDistancia);
                        numCaminhos.put(w, numCaminhos.get(v));
                        predecessores.put(w, new ArrayList<>());
                        predecessores.get(w).add(v);
                        fila.offer(new Par(w, novaDistancia));
                    } else if (novaDistancia == distancias.get(w)) {
                        numCaminhos.put(w, numCaminhos.get(w) + numCaminhos.get(v));
                        predecessores.get(w).add(v);
                    }
                }
            }
            
            // Acumular dependências
            Map<Integer, Double> dependencias = new HashMap<>();
            for (int v : vertices.keySet()) {
                dependencias.put(v, 0.0);
            }
            
            // Processar vértices em ordem decrescente de distância
            List<Integer> ordenados = new ArrayList<>(vertices.keySet());
            ordenados.sort((a, b) -> Double.compare(distancias.get(b), distancias.get(a)));
            
            for (int w : ordenados) {
                if (w != s && !distancias.get(w).isInfinite()) {
                    for (int v : predecessores.get(w)) {
                        if (numCaminhos.get(w) > 0) {
                            double contribuicao = (double) numCaminhos.get(v) / numCaminhos.get(w);
                            contribuicao *= (1.0 + dependencias.get(w));
                            dependencias.put(v, dependencias.get(v) + contribuicao);
                        }
                    }
                    
                    if (w != s) {
                        centralidades.put(w, centralidades.get(w) + dependencias.get(w));
                    }
                }
            }
        }
        
        // Normalizar para grafos não-direcionados
        if (!direcionado) {
            for (int v : vertices.keySet()) {
                centralidades.put(v, centralidades.get(v) / 2.0);
            }
        }
        
        return centralidades;
    }
    
    /**
     * (1.0 ponto) Gera um grafo aleatório
     */
    public static Grafo gerarGrafoAleatorio(int numVertices, int numArestas, boolean conexo) {
        Random random = new Random();
        Grafo grafo = new Grafo(false);
        
        // Criar vértices
        for (int i = 1; i <= numVertices; i++) {
            grafo.adicionarVertice(i, "Vertice " + i);
        }
        
        Set<String> arestasExistentes = new HashSet<>();
        
        if (conexo) {
            // Garantir conectividade criando uma árvore geradora
            List<Integer> verticesConectados = new ArrayList<>();
            List<Integer> verticesRestantes = new ArrayList<>();
            
            verticesConectados.add(1);
            for (int i = 2; i <= numVertices; i++) {
                verticesRestantes.add(i);
            }
            
            // Conectar todos os vértices
            while (!verticesRestantes.isEmpty()) {
                int idxOrigem = random.nextInt(verticesConectados.size());
                int origem = verticesConectados.get(idxOrigem);
                
                int idxDestino = random.nextInt(verticesRestantes.size());
                int destino = verticesRestantes.remove(idxDestino);
                
                double peso = 1 + random.nextInt(100);
                grafo.adicionarAresta(origem, destino, peso);
                arestasExistentes.add(Math.min(origem, destino) + "-" + Math.max(origem, destino));
                
                verticesConectados.add(destino);
            }
        }
        
        // Adicionar arestas restantes aleatoriamente
        int arestasAdicionadas = arestasExistentes.size();
        int tentativas = 0;
        int maxTentativas = numArestas * 10;
        
        while (arestasAdicionadas < numArestas && tentativas < maxTentativas) {
            int origem = 1 + random.nextInt(numVertices);
            int destino = 1 + random.nextInt(numVertices);
            
            if (origem != destino) {
                String chave = Math.min(origem, destino) + "-" + Math.max(origem, destino);
                
                if (!arestasExistentes.contains(chave)) {
                    double peso = 1 + random.nextInt(100);
                    grafo.adicionarAresta(origem, destino, peso);
                    arestasExistentes.add(chave);
                    arestasAdicionadas++;
                }
            }
            
            tentativas++;
        }
        
        System.out.println("Grafo aleatório gerado com " + numVertices + " vértices e " + 
                         arestasAdicionadas + " arestas. Conexo: " + conexo);
        
        return grafo;
    }
    
    /**
     * Retorna informações sobre o grafo
     */
    public void imprimirInformacoes() {
        System.out.println("\n=== Informações do Grafo ===");
        System.out.println("Tipo: " + (direcionado ? "Direcionado" : "Não-direcionado"));
        System.out.println("Número de vértices: " + vertices.size());
        System.out.println("Número de arestas: " + arestas.size());
        System.out.println("Conexo: " + (isConexo() ? "Sim" : "Não"));
        
        if (!isConexo()) {
            List<Set<Integer>> componentes = obterComponentes();
            System.out.println("Número de componentes: " + componentes.size());
            for (int i = 0; i < componentes.size(); i++) {
                System.out.println("  Componente " + (i + 1) + ": " + componentes.get(i).size() + " vértices");
            }
        }
        
        System.out.println("Euleriano: " + (isEuleriano() ? "Sim" : "Não"));
        System.out.println("Cíclico: " + (isCiclico() ? "Sim" : "Não"));
    }
    
    public Map<Integer, Vertice> getVertices() {
        return vertices;
    }
    
    public List<Aresta> getArestas() {
        return arestas;
    }
    
    /**
     * Classe auxiliar para representar um par (vértice, distância)
     */
    private static class Par {
        int vertice;
        double distancia;
        
        Par(int vertice, double distancia) {
            this.vertice = vertice;
            this.distancia = distancia;
        }
    }
}
