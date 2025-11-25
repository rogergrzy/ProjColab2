import java.io.IOException;
import java.util.*;


public class RedeSocialApp {
    public static void main(String[] args) {
        try {
            System.out.println("========================================");
            System.out.println("REDE SOCIAL - ANÁLISE DE GRAFOS");
            System.out.println("========================================\n");

            final int NUM_USUARIOS = 7500;
            final int NUM_CONEXOES = 50000;
            final boolean REDE_CONECTADA = true;

            System.out.println("   GERANDO REDE SOCIAL...");
            System.out.println("   - Usuários: " + NUM_USUARIOS);
            System.out.println("   - Conexões: " + NUM_CONEXOES);
            System.out.println("   - Tipo: Rede " + (REDE_CONECTADA ? "Conectada" : "com Comunidades Isoladas"));

            Grafo redeSocial = Grafo.gerarGrafoAleatorio(NUM_USUARIOS, NUM_CONEXOES, REDE_CONECTADA);

            String arquivoRede = "rede_social.net";
            System.out.println("\n   SALVANDO REDE EM ARQUIVO");
            redeSocial.gravarArquivo(arquivoRede);

            System.out.println("\n   INFORMAÇÕES DO GRAFO ");
            redeSocial.imprimirInformacoes();

            System.out.println("\n   IDENTIFICANDO USUÁRIOS INFLUENTES (Usuários com maior centralidade)");

            // Proximidade
            System.out.println("\n   a) Calculando Centralidade de Proximidade...");
            long inicio = System.currentTimeMillis();
            Map<Integer, Double> proximidade = redeSocial.calcularCentralidadeProximidade();
            long tempo = System.currentTimeMillis() - inicio;
            System.out.println("      Tempo de cálculo: " + tempo + "ms");
            System.out.println("                      : " + tempo/1000 + "s");
            
            System.out.println("\n   TOP 10 USUÁRIOS POR CENTRALIDADE DE PROXIMIDADE:");
            List<Map.Entry<Integer, Double>> topProximidade = new ArrayList<>(proximidade.entrySet());
            topProximidade.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            
            for (int i = 0; i < Math.min(10, topProximidade.size()); i++) {
                Map.Entry<Integer, Double> entry = topProximidade.get(i);
                System.out.printf("   %2d. Usuário %d - Centralidade: %.6f%n", 
                                (i + 1), entry.getKey(), entry.getValue());
            }
            
            // Intermediação
            System.out.println("\n   b) Calculando Centralidade de Intermediação...");
            inicio = System.currentTimeMillis();
            Map<Integer, Double> intermediacao = redeSocial.calcularCentralidadeIntermediacao();
            tempo = System.currentTimeMillis() - inicio;
            System.out.println("      Tempo de cálculo: " + tempo + "ms");
            System.out.println("                      : " + tempo/1000 + "s");

            System.out.println("\n   TOP 10 USUÁRIOS POR CENTRALIDADE DE INTERMEDIAÇÃO:");
            System.out.println("   (Usuários que conectam diferentes grupos na rede)");
            List<Map.Entry<Integer, Double>> topIntermediacao = new ArrayList<>(intermediacao.entrySet());
            topIntermediacao.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            
            for (int i = 0; i < Math.min(10, topIntermediacao.size()); i++) {
                Map.Entry<Integer, Double> entry = topIntermediacao.get(i);
                System.out.printf("   %2d. Usuário %d - Centralidade: %.2f%n", 
                                (i + 1), entry.getKey(), entry.getValue());
            }

            System.out.println("\n   CARREGANDO ARQUIVO...");
            Grafo redeCarregada = Grafo.carregarArquivo(arquivoRede);
            System.out.println("   Rede carregada com sucesso!");
            System.out.println("   Vértices: " + redeCarregada.getVertices().size());
            System.out.println("   Arestas: " + redeCarregada.getArestas().size());

            System.out.println("\n========================================");
            System.out.println("DEMONSTRAÇÃO COM REDE MENOR");
            System.out.println("========================================\n");
            
            demonstrarFuncionalidades();

            System.out.println("\n========================================");
            System.out.println("ANÁLISE CONCLUÍDA");
            System.out.println("========================================");
        } catch (IOException e) {
            System.err.println("Erro ao manipular arquivos: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erro durante execução: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void demonstrarFuncionalidades() throws IOException {
        System.out.println("Criando rede de exemplo com 100 usuários e 300 conexões...");

        Grafo exemplo = Grafo.gerarGrafoAleatorio(100, 300, true);
        System.out.println("\nTestando todas as funcionalidades:");
        System.out.println("\n1. Verificação de Conectividade:");
        boolean conexo = exemplo.isConexo();
        System.out.println("   A rede está " + (conexo ? "totalmente conectada" : "fragmentada em comunidades"));

        if (!conexo) {
            System.out.println("\n2. Componentes da Rede:");
            List<Set<Integer>> componentes = exemplo.obterComponentes();
            System.out.println("   Número de comunidades isoladas: " + componentes.size());
            for (int i = 0; i < componentes.size(); i++) {
                System.out.println("   Comunidade " + (i + 1) + ": " + componentes.get(i).size() + " usuários");
            }
        }

        System.out.println("\n3. Propriedade Euleriana:");
        boolean euleriano = exemplo.isEuleriano();
        System.out.println("   A rede " + (euleriano ? "possui" : "não possui") + " um ciclo Euleriano");
        System.out.println("   (possibilidade de visitar todos usuários sem repetir conexões)");

        System.out.println("\n4. Detecção de Ciclos:");
        boolean ciclico = exemplo.isCiclico();
        System.out.println("   A rede " + (ciclico ? "contém" : "não contém") + " ciclos");
        System.out.println("   (grupos fechados de amigos que formam círculos)");

        System.out.println("\n5. Persistência de Dados:");
        String arquivo = "exemplo_rede_social.net";
        exemplo.gravarArquivo(arquivo);
        Grafo carregado = Grafo.carregarArquivo(arquivo);
        System.out.println("   Rede salva e carregada com sucesso!");

        System.out.println("\n6. Demonstração com Rede Desconectada:");
        Grafo redeDesconectada = Grafo.gerarGrafoAleatorio(50, 40, false);
        redeDesconectada.imprimirInformacoes();
    }
}
