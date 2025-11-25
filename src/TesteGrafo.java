import java.io.IOException;
import java.util.*;

/**
 * Programa de teste com grafo menor para validação de funcionalidades
 */
public class TesteGrafo {
    
    public static void main(String[] args) {
        try {
            System.out.println("========================================");
            System.out.println("TESTE DE FUNCIONALIDADES - GRAFO PEQUENO");
            System.out.println("========================================\n");
            
            // Teste 1: Criar grafo manualmente
            System.out.println("TESTE 1: Criação Manual de Grafo");
            System.out.println("----------------------------------");
            Grafo grafo1 = new Grafo(false);
            
            // Adicionar vértices
            for (int i = 1; i <= 8; i++) {
                grafo1.adicionarVertice(i, "Nó " + i);
            }
            
            // Adicionar arestas
            grafo1.adicionarAresta(1, 2, 5);
            grafo1.adicionarAresta(1, 3, 10);
            grafo1.adicionarAresta(2, 3, 3);
            grafo1.adicionarAresta(2, 4, 8);
            grafo1.adicionarAresta(3, 4, 2);
            grafo1.adicionarAresta(4, 5, 7);
            grafo1.adicionarAresta(5, 6, 4);
            grafo1.adicionarAresta(6, 7, 6);
            grafo1.adicionarAresta(7, 8, 9);
            grafo1.adicionarAresta(8, 5, 1);
            
            System.out.println("Grafo criado com 8 vértices e 10 arestas");
            grafo1.imprimirInformacoes();
            
            // Teste 2: Gravar arquivo
            System.out.println("\n\nTESTE 2: Gravação em Arquivo");
            System.out.println("----------------------------------");
            String arquivo1 = "teste_grafo.net";
            grafo1.gravarArquivo(arquivo1);
            
            // Teste 3: Carregar arquivo
            System.out.println("\n\nTESTE 3: Carregamento de Arquivo");
            System.out.println("----------------------------------");
            Grafo grafo2 = Grafo.carregarArquivo(arquivo1);
            System.out.println("Vértices carregados: " + grafo2.getVertices().size());
            System.out.println("Arestas carregadas: " + grafo2.getArestas().size());
            
            // Teste 4: Carregar exemplo Pajek
            System.out.println("\n\nTESTE 4: Carregar Exemplo Pajek");
            System.out.println("----------------------------------");
            Grafo grafoPajek = Grafo.carregarArquivo("exemplo_pajek.net");
            grafoPajek.imprimirInformacoes();
            
            // Teste 5: Grafo desconexo
            System.out.println("\n\nTESTE 5: Grafo Desconexo");
            System.out.println("----------------------------------");
            Grafo grafoDesconexo = new Grafo(false);
            
            // Componente 1: nós 1-3
            grafoDesconexo.adicionarVertice(1, "A");
            grafoDesconexo.adicionarVertice(2, "B");
            grafoDesconexo.adicionarVertice(3, "C");
            grafoDesconexo.adicionarAresta(1, 2, 1);
            grafoDesconexo.adicionarAresta(2, 3, 1);
            
            // Componente 2: nós 4-5
            grafoDesconexo.adicionarVertice(4, "D");
            grafoDesconexo.adicionarVertice(5, "E");
            grafoDesconexo.adicionarAresta(4, 5, 1);
            
            // Componente 3: nó isolado
            grafoDesconexo.adicionarVertice(6, "F");
            
            System.out.println("Criado grafo com 3 componentes");
            grafoDesconexo.imprimirInformacoes();
            
            List<Set<Integer>> componentes = grafoDesconexo.obterComponentes();
            System.out.println("\nDetalhes dos componentes:");
            for (int i = 0; i < componentes.size(); i++) {
                System.out.println("Componente " + (i + 1) + ": " + componentes.get(i));
            }
            
            // Teste 6: Grafo Euleriano
            System.out.println("\n\nTESTE 6: Grafo Euleriano");
            System.out.println("----------------------------------");
            Grafo grafoEuleriano = new Grafo(false);
            
            // Criar ciclo simples (todos grau 2)
            for (int i = 1; i <= 4; i++) {
                grafoEuleriano.adicionarVertice(i, "V" + i);
            }
            grafoEuleriano.adicionarAresta(1, 2, 1);
            grafoEuleriano.adicionarAresta(2, 3, 1);
            grafoEuleriano.adicionarAresta(3, 4, 1);
            grafoEuleriano.adicionarAresta(4, 1, 1);
            
            System.out.println("Grafo em ciclo (todos vértices grau 2):");
            System.out.println("É Euleriano? " + grafoEuleriano.isEuleriano());
            
            // Teste 7: Grafo Cíclico
            System.out.println("\n\nTESTE 7: Detecção de Ciclos");
            System.out.println("----------------------------------");
            
            // Grafo com ciclo
            Grafo grafoCiclo = new Grafo(false);
            for (int i = 1; i <= 4; i++) {
                grafoCiclo.adicionarVertice(i, "N" + i);
            }
            grafoCiclo.adicionarAresta(1, 2, 1);
            grafoCiclo.adicionarAresta(2, 3, 1);
            grafoCiclo.adicionarAresta(3, 1, 1);
            grafoCiclo.adicionarAresta(3, 4, 1);
            
            System.out.println("Grafo com ciclo 1-2-3-1:");
            System.out.println("É Cíclico? " + grafoCiclo.isCiclico());
            
            // Grafo sem ciclo (árvore)
            Grafo grafoArvore = new Grafo(false);
            for (int i = 1; i <= 4; i++) {
                grafoArvore.adicionarVertice(i, "T" + i);
            }
            grafoArvore.adicionarAresta(1, 2, 1);
            grafoArvore.adicionarAresta(1, 3, 1);
            grafoArvore.adicionarAresta(1, 4, 1);
            
            System.out.println("\nGrafo árvore (sem ciclos):");
            System.out.println("É Cíclico? " + grafoArvore.isCiclico());
            
            // Teste 8: Centralidades
            System.out.println("\n\nTESTE 8: Centralidades");
            System.out.println("----------------------------------");
            
            // Criar grafo estrela para teste
            Grafo grafoEstrela = new Grafo(false);
            grafoEstrela.adicionarVertice(1, "Centro");
            for (int i = 2; i <= 6; i++) {
                grafoEstrela.adicionarVertice(i, "Folha" + i);
                grafoEstrela.adicionarAresta(1, i, 1);
            }
            
            System.out.println("Grafo em estrela (nó 1 no centro):");
            
            Map<Integer, Double> proximidade = grafoEstrela.calcularCentralidadeProximidade();
            System.out.println("\nCentralidade de Proximidade:");
            for (Map.Entry<Integer, Double> entry : proximidade.entrySet()) {
                System.out.printf("  Nó %d: %.4f%n", entry.getKey(), entry.getValue());
            }
            
            Map<Integer, Double> intermediacao = grafoEstrela.calcularCentralidadeIntermediacao();
            System.out.println("\nCentralidade de Intermediação:");
            for (Map.Entry<Integer, Double> entry : intermediacao.entrySet()) {
                System.out.printf("  Nó %d: %.2f%n", entry.getKey(), entry.getValue());
            }
            
            // Teste 9: Gerador de Grafo Aleatório
            System.out.println("\n\nTESTE 9: Gerador de Grafo Aleatório");
            System.out.println("----------------------------------");
            
            System.out.println("a) Grafo Conexo:");
            Grafo aleatorio1 = Grafo.gerarGrafoAleatorio(20, 40, true);
            System.out.println("   Conexo? " + aleatorio1.isConexo());
            
            System.out.println("\nb) Grafo Possivelmente Desconexo:");
            Grafo aleatorio2 = Grafo.gerarGrafoAleatorio(20, 25, false);
            System.out.println("   Conexo? " + aleatorio2.isConexo());
            if (!aleatorio2.isConexo()) {
                System.out.println("   Componentes: " + aleatorio2.obterComponentes().size());
            }
            
            // Teste 10: Grafo Médio
            System.out.println("\n\nTESTE 10: Grafo de Médio Porte");
            System.out.println("----------------------------------");
            System.out.println("Gerando grafo com 500 vértices e 2000 arestas...");
            
            Grafo grafoMedio = Grafo.gerarGrafoAleatorio(500, 2000, true);
            
            System.out.println("\nAnálise do grafo médio:");
            System.out.println("Vértices: " + grafoMedio.getVertices().size());
            System.out.println("Arestas: " + grafoMedio.getArestas().size());
            System.out.println("Conexo: " + grafoMedio.isConexo());
            System.out.println("Euleriano: " + grafoMedio.isEuleriano());
            System.out.println("Cíclico: " + grafoMedio.isCiclico());
            
            System.out.println("\nCalculando centralidades (pode demorar um pouco)...");
            long inicio = System.currentTimeMillis();
            Map<Integer, Double> centProx = grafoMedio.calcularCentralidadeProximidade();
            long tempoProx = System.currentTimeMillis() - inicio;
            System.out.println("Tempo para Proximidade: " + tempoProx + "ms");
            
            // Mostrar top 5
            List<Map.Entry<Integer, Double>> topProx = new ArrayList<>(centProx.entrySet());
            topProx.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            System.out.println("\nTop 5 por Centralidade de Proximidade:");
            for (int i = 0; i < Math.min(5, topProx.size()); i++) {
                System.out.printf("%d. Nó %d: %.6f%n", (i + 1), 
                                topProx.get(i).getKey(), topProx.get(i).getValue());
            }
            
            // Salvar grafo médio
            grafoMedio.gravarArquivo("grafo_medio.net");
            System.out.println("\nGrafo médio salvo em: grafo_medio.net");
            
            System.out.println("\n========================================");
            System.out.println("TODOS OS TESTES CONCLUÍDOS COM SUCESSO!");
            System.out.println("========================================");
            
        } catch (IOException e) {
            System.err.println("Erro ao manipular arquivos: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erro durante execução: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
