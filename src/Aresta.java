public class Aresta {
    private int origem;
    private int destino;
    private double peso;
    
    public Aresta(int origem, int destino, double peso) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    // getter e setters
    public int getOrigem() {return origem;}
    public int getDestino() {return destino;}
    public double getPeso() {return peso;}
    public void setPeso(double peso) {this.peso = peso;}
    
    @Override
    public String toString() {
        return origem + " " + destino + " " + peso;
    }
}
