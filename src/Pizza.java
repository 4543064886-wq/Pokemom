public class Pizza extends Comida {
    private char tamanho;

    public Pizza(String nome, double precoBase, char tamanho) {
        this.tamanho = tamanho;
        super(nome, precoBase);
    }

}
