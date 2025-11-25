import java.io.IOException;
import java.util.*;

/**
 * APLICAÇÃO: REDE SOCIAL DE RECOMENDAÇÃO E ANÁLISE DE INFLUÊNCIA
 * 
 * Modelagem do Problema:
 * Esta aplicação modela uma rede social onde:
 * - Vértices: Representam usuários da rede social
 * - Arestas: Representam conexões/interações entre usuários
 * - Pesos: Representam a força da conexão (frequência de interação, likes, comentários, etc.)
 * 
 * Características:
 * - Mínimo de 5.000 usuários (vértices)
 * - Mínimo de 20.000 conexões (arestas)
 * - Grafo não-direcionado (amizades são bidirecionais)
 * 
 * Funcionalidades implementadas:
 * 1. Verificação de conectividade da rede
 * 2. Identificação de comunidades isoladas
 * 3. Análise de ciclos (grupos fechados de amigos)
 * 4. Cálculo de usuários mais centrais (influenciadores):
 *    - Centralidade de Proximidade: usuários que alcançam rapidamente outros
 *    - Centralidade de Intermediação: usuários que conectam diferentes grupos
 * 
 * Aplicações práticas:
 * - Recomendação de amigos
 * - Identificação de influenciadores digitais
 * - Detecção de comunidades
 * - Análise de propagação de informação
 * - Estratégias de marketing viral
 */
public class RedeSocialApp {
    
    public static void main(String[] args) {
        try {
            System.out.println("========================================");
            System.out.println("REDE SOCIAL - ANÁLISE DE GRAFOS");
            System.out.println("========================================\n");
            
            // Parâmetros da rede social
            final int NUM_USUARIOS = 5500;      // Número de usuários
            final int NUM_CONEXOES = 25000;     // Número de conexões
            final boolean REDE_CONECTADA = true; // Rede totalmente conectada
            
            System.out.println("1. GERANDO REDE SOCIAL...");
            System.out.println("   - Usuários: " + NUM_USUARIOS);
            System.out.println("   - Conexões: " + NUM_CONEXOES);
            System.out.println("   - Tipo: Rede " + (REDE_CONECTADA ? "Conectada" : "com Comunidades Isoladas"));
            
            // Gerar grafo da rede social
            Grafo redeSocial = Grafo.gerarGrafoAleatorio(NUM_USUARIOS, NUM_CONEXOES, REDE_CONECTADA);
            
            // Salvar em arquivo
            String arquivoRede = "rede_social.net";
            System.out.println("\n2. SALVANDO REDE EM ARQUIVO...");
            redeSocial.gravarArquivo(arquivoRede);
            
            // Análise da rede
            System.out.println("\n3. ANALISANDO PROPRIEDADES DA REDE...");
            redeSocial.imprimirInformacoes();
            
            // Análise de centralidade - encontrar influenciadores
            System.out.println("\n4. IDENTIFICANDO USUÁRIOS INFLUENTES...");
            System.out.println("   (Calculando centralidades - pode levar alguns minutos para grafos grandes)");
            
            // Centralidade de Proximidade
            System.out.println("\n   a) Calculando Centralidade de Proximidade...");
            long inicio = System.currentTimeMillis();
            Map<Integer, Double> proximidade = redeSocial.calcularCentralidadeProximidade();
            long tempo = System.currentTimeMillis() - inicio;
            System.out.println("      Tempo de cálculo: " + tempo + "ms");
            System.out.println("      Tempo de cálculo(s) " + tempo/1000 + "s");
            
            // Top 10 usuários por proximidade
            System.out.println("\n   TOP 10 USUÁRIOS POR CENTRALIDADE DE PROXIMIDADE:");
            System.out.println("   (Usuários que alcançam rapidamente outros na rede)");
            List<Map.Entry<Integer, Double>> topProximidade = new ArrayList<>(proximidade.entrySet());
            topProximidade.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            
            for (int i = 0; i < Math.min(10, topProximidade.size()); i++) {
                Map.Entry<Integer, Double> entry = topProximidade.get(i);
                System.out.printf("   %2d. Usuário %d - Centralidade: %.6f%n", 
                                (i + 1), entry.getKey(), entry.getValue());
            }
            
            // Centralidade de Intermediação
            System.out.println("\n   b) Calculando Centralidade de Intermediação...");
            System.out.println("      (Este cálculo pode ser mais demorado para grafos grandes)");
            inicio = System.currentTimeMillis();
            Map<Integer, Double> intermediacao = redeSocial.calcularCentralidadeIntermediacao();
            tempo = System.currentTimeMillis() - inicio;
            System.out.println("      Tempo de cálculo: " + tempo + "ms");
            System.out.println("      Tempo de cálculo(s): " + tempo/1000 + "s");
            
            // Top 10 usuários por intermediação
            System.out.println("\n   TOP 10 USUÁRIOS POR CENTRALIDADE DE INTERMEDIAÇÃO:");
            System.out.println("   (Usuários que conectam diferentes grupos na rede)");
            List<Map.Entry<Integer, Double>> topIntermediacao = new ArrayList<>(intermediacao.entrySet());
            topIntermediacao.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            
            for (int i = 0; i < Math.min(10, topIntermediacao.size()); i++) {
                Map.Entry<Integer, Double> entry = topIntermediacao.get(i);
                System.out.printf("   %2d. Usuário %d - Centralidade: %.2f%n", 
                                (i + 1), entry.getKey(), entry.getValue());
            }
            
            // Demonstração de carregamento de arquivo
            System.out.println("\n5. DEMONSTRANDO CARREGAMENTO DE ARQUIVO...");
            Grafo redeCarregada = Grafo.carregarArquivo(arquivoRede);
            System.out.println("   Rede carregada com sucesso!");
            System.out.println("   Vértices: " + redeCarregada.getVertices().size());
            System.out.println("   Arestas: " + redeCarregada.getArestas().size());
            
            // Análise adicional: exemplo com rede menor para demonstração completa
            System.out.println("\n========================================");
            System.out.println("DEMONSTRAÇÃO COM REDE MENOR");
            System.out.println("========================================\n");
            
            demonstrarFuncionalidades();
            
            // Relatório final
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
    
    /**
     * Demonstra todas as funcionalidades com uma rede menor
     */
    private static void demonstrarFuncionalidades() throws IOException {
        System.out.println("Criando rede de exemplo com 100 usuários e 300 conexões...");
        
        // Criar grafo de exemplo
        Grafo exemplo = Grafo.gerarGrafoAleatorio(100, 300, true);
        
        System.out.println("\nTestando todas as funcionalidades:");
        
        // 1. Verificar se é conexo
        System.out.println("\n1. Verificação de Conectividade:");
        boolean conexo = exemplo.isConexo();
        System.out.println("   A rede está " + (conexo ? "totalmente conectada" : "fragmentada em comunidades"));
        
        // 2. Mostrar componentes
        if (!conexo) {
            System.out.println("\n2. Componentes da Rede:");
            List<Set<Integer>> componentes = exemplo.obterComponentes();
            System.out.println("   Número de comunidades isoladas: " + componentes.size());
            for (int i = 0; i < componentes.size(); i++) {
                System.out.println("   Comunidade " + (i + 1) + ": " + componentes.get(i).size() + " usuários");
            }
        }
        
        // 3. Verificar se é Euleriano
        System.out.println("\n3. Propriedade Euleriana:");
        boolean euleriano = exemplo.isEuleriano();
        System.out.println("   A rede " + (euleriano ? "possui" : "não possui") + " um ciclo Euleriano");
        System.out.println("   (possibilidade de visitar todos usuários sem repetir conexões)");
        
        // 4. Verificar se é cíclico
        System.out.println("\n4. Detecção de Ciclos:");
        boolean ciclico = exemplo.isCiclico();
        System.out.println("   A rede " + (ciclico ? "contém" : "não contém") + " ciclos");
        System.out.println("   (grupos fechados de amigos que formam círculos)");
        
        // 5. Salvar e carregar
        System.out.println("\n5. Persistência de Dados:");
        String arquivo = "exemplo_rede.net";
        exemplo.gravarArquivo(arquivo);
        Grafo carregado = Grafo.carregarArquivo(arquivo);
        System.out.println("   Rede salva e carregada com sucesso!");
        
        // 6. Criar rede desconectada para demonstração
        System.out.println("\n6. Demonstração com Rede Desconectada:");
        Grafo redeDesconectada = Grafo.gerarGrafoAleatorio(50, 40, false);
        redeDesconectada.imprimirInformacoes();
    }
}
