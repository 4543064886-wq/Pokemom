public class Comida {

    private String nome;
    private double precoBase;

    public Comida (String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public double calcularPreco() {
        return precoBase;
    }
}
