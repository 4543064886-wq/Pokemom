public class Pokemom {
private String nome;
    private String tipo;
    private char estagio;
    private int nivel;
    private boolean shiny;
    private double vida;
    private double ataque;
    private double ataqueEspecial;
    private double velocidade;
    private double defesa;
    private double defesaEspecial;
    private String apelido;


    
    public Pokemom(String nome, String tipo, char estagio, int nivel, boolean shiny, double vida, double ataque,
            double ataqueEspecial, double velocidade, double defesa, double defesaEspecial, String apelido) {
        this.nome = nome;
        this.tipo = tipo;
        this.estagio = estagio;
        this.nivel = nivel;
        this.shiny = shiny;
        this.vida = vida;
        this.ataque = ataque;
        this.ataqueEspecial = ataqueEspecial;
        this.velocidade = velocidade;
        this.defesa = defesa;
        this.defesaEspecial = defesaEspecial;
        this.apelido = apelido;
    }
    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public char getEstagio() {
        return estagio;
    }
    public int getNivel() {
        return nivel;
    }
    public boolean isShiny() {
        return shiny;
    }
    public double getVida() {
        return vida;
    }
    public double getAtaque() {
        return ataque;
    }
    public double getAtaqueEspecial() {
        return ataqueEspecial;
    }
    public double getVelocidade() {
        return velocidade;
    }
    public double getDefesa() {
        return defesa;
    }
    public double getDefesaEspecial() {
        return defesaEspecial;
    }
    public String getApelido() {
        return apelido;
    }
    
}
