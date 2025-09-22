import java.util.Random;

public class Batalha {
    private Jogador jogador;
    private Pokemon pokemonSelvagem;
    private Random random = new Random();

    public Batalha(Jogador jogador, Pokemon pokemonSelvagem) {
        this.jogador = jogador;
        this.pokemonSelvagem = pokemonSelvagem;
    }

    // Mensagem inicial
    public String iniciar() {
        return "Um " + pokemonSelvagem.getNome() + " selvagem apareceu!";
    }

    // Simula ataque simples (sem cálculos de dano elaborados ainda)
    public String atacar() {
        int chance = random.nextInt(100);

        if (chance < 60) { // 60% de chance de acertar
            return "Você atacou e acertou o " + pokemonSelvagem.getNome() + "!";
        } else {
            return "O ataque errou! O " + pokemonSelvagem.getNome() + " contra-atacou!";
        }
    }

    // Capturar Pokémon (chance simples)
    public String capturar() {
        int chance = random.nextInt(100);

        if (chance < 50) { // 50% de chance de captura
            jogador.capturarPokemon(pokemonSelvagem);
            return "Você capturou o " + pokemonSelvagem.getNome() + "!";
        } else {
            return "O " + pokemonSelvagem.getNome() + " escapou da Pokébola!";
        }
    }

    // Fugir da batalha
    public String fugir() {
        return "Você fugiu da batalha contra " + pokemonSelvagem.getNome() + ".";
    }

    public Pokemon getPokemonSelvagem() {
        return pokemonSelvagem;
    }
}
