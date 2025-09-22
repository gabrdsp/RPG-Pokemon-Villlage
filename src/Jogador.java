import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private String genero;
    private int idade;
    private String cidade;
    private List<Pokemon> pokemons;
    private int berries;

    public Jogador(String nome, String genero, int idade, String cidade) {
        this.nome = nome;
        this.genero = genero;
        this.idade = idade;
        this.cidade = cidade;
        this.pokemons = new ArrayList<>();
        this.berries = 0;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }

    // Gerenciar Pokémon
    public void capturarPokemon(Pokemon p) {
        pokemons.add(p);
    }

    // Gerenciar Berries
    public void adicionarBerries(int quantidade) {
        this.berries += quantidade;
    }

    public int getBerries() {
        return berries;
    }
}
