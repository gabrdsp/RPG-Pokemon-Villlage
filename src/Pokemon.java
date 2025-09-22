public class Pokemon {
    private String nome;
    private int nivel;
    private String tipo;

    public Pokemon(String nome, int nivel, String tipo) {
        this.nome = nome;
        this.nivel = nivel;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public String getTipo() {
        return tipo;
    }
}
