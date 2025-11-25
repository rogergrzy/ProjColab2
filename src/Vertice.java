/**
 * Classe que representa um vértice do grafo
 */
public class Vertice {
    private int id;
    private String rotulo;
    
    public Vertice(int id, String rotulo) {
        this.id = id;
        this.rotulo = rotulo;
    }
    
    public int getId() {
        return id;
    }
    
    public String getRotulo() {
        return rotulo;
    }
    
    public void setRotulo(String rotulo) {
        this.rotulo = rotulo;
    }
    
    @Override
    public String toString() {
        return id + " \"" + rotulo + "\"";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vertice vertice = (Vertice) obj;
        return id == vertice.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
