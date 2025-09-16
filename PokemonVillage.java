import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class PokemonVillage {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static Jogador jogador;
    
    public static void main(String[] args) {
        iniciarJogo();
    }
    
    private static void iniciarJogo() {
        System.out.println("=== BEM-VINDO AO MUNDO POKÉMON ===");
        criarPersonagem();
        menuPrincipal();
    }
    
    private static void criarPersonagem() {
        System.out.println("\nVamos criar seu personagem!");
        
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Garoto ou Garota? (M/F): ");
        String genero = scanner.nextLine();
        
        System.out.print("Digite sua idade: ");
        int idade = Integer.parseInt(scanner.nextLine());
        
        jogador = new Jogador(nome, genero, idade, "Cidade de Girassol");
        System.out.println("\nPersonagem criado com sucesso!");
        System.out.println("Bem-vindo(a) " + nome + " à Cidade de Girassol!");
    }
    
    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Ir para o Laboratório do Professor");
            System.out.println("2. Ir para o Lago");
            System.out.println("3. Ir para a Floresta");
            System.out.println("4. Ir para a Fazendinha");
            System.out.println("5. Ver Meus Pokémon");
            System.out.println("6. Ver Pokédex");
            System.out.println("7. Ver Informações do Jogador");
            System.out.println("8. Sair do Jogo");
            
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());
            
            switch (opcao) {
                case 1:
                    laboratorioProfessor();
                    break;
                case 2:
                    irParaLago();
                    break;
                case 3:
                    irParaFloresta();
                    break;
                case 4:
                    irParaFazenda();
                    break;
                case 5:
                    verMeusPokemon();
                    break;
                case 6:
                    verPokedex();
                    break;
                case 7:
                    verInfoJogador();
                    break;
                case 8:
                    System.out.println("Obrigado por jogar! Até mais!");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private static void laboratorioProfessor() {
        if (jogador.getPokemons().isEmpty()) {
            System.out.println("\nProfessor Cerejeira: Olá " + jogador.getNome() + "!");
            System.out.println("Bem-vindo ao mundo Pokémon! Escolha seu Pokémon inicial:");
            System.out.println("1. Cyndaquil 🔥");
            System.out.println("2. Chickorita 🌿");
            System.out.println("3. Totodile 🌊");
            
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());
            
            Pokemon pokemonInicial = null;
            switch (opcao) {
                case 1:
                    pokemonInicial = new Pokemon("Cyndaquil", 5, "Fogo", 100, 50);
                    break;
                case 2:
                    pokemonInicial = new Pokemon("Chickorita", 5, "Planta", 100, 50);
                    break;
                case 3:
                    pokemonInicial = new Pokemon("Totodile", 5, "Água", 100, 50);
                    break;
                default:
                    System.out.println("Escolha inválida! Cyndaquil foi escolhido por padrão.");
                    pokemonInicial = new Pokemon("Cyndaquil", 5, "Fogo", 100, 50);
            }
            
            jogador.adicionarPokemon(pokemonInicial);
            jogador.adicionarPokedex(pokemonInicial.getNome());
            System.out.println("Parabéns! Você recebeu " + pokemonInicial.getNome() + "!");
            System.out.println("Professor: Também receba esta Pokédex para registrar seus Pokémon!");
        } else {
            System.out.println("Professor Cerejeira: Olá " + jogador.getNome() + "!");
            System.out.println("Como estão suas aventuras Pokémon?");
        }
    }
    
    private static void irParaLago() {
        if (jogador.getPokemons().isEmpty()) {
            System.out.println("Você precisa de um Pokémon primeiro! Visite o Professor.");
            return;
        }
        
        System.out.println("\n=== LAGO ===");
        System.out.println("Você está pescando no lago...");
        
        // 50% de chance de encontrar um Pokémon
        if (random.nextBoolean()) {
            Pokemon[] pokemonsAgua = {
                new Pokemon("Totodile", random.nextInt(5) + 3, "Água", 80, 40),
                new Pokemon("Marill", random.nextInt(5) + 3, "Água", 70, 35),
                new Pokemon("Wooper", random.nextInt(5) + 3, "Água", 60, 30),
                new Pokemon("Psyduck", random.nextInt(5) + 3, "Água", 65, 32)
            };
            
            Pokemon pokemonSelvagem = pokemonsAgua[random.nextInt(pokemonsAgua.length)];
            System.out.println("Um " + pokemonSelvagem.getNome() + " selvagem apareceu!");
            
            batalharPokemon(pokemonSelvagem);
        } else {
            System.out.println("Nenhum Pokémon mordeu a isca desta vez...");
        }
    }
    
    private static void irParaFloresta() {
        if (jogador.getPokemons().isEmpty()) {
            System.out.println("Você precisa de um Pokémon primeiro! Visite o Professor.");
            return;
        }
        
        System.out.println("\n=== FLORESTA ===");
        System.out.println("Você está explorando a floresta...");
        
        // Sempre encontra um Pokémon na floresta
        Pokemon[] pokemonsFloresta = {
            new Pokemon("Pikachu", random.nextInt(5) + 3, "Elétrico", 70, 35),
            new Pokemon("Caterpie", random.nextInt(5) + 3, "Inseto", 50, 25),
            new Pokemon("Weedle", random.nextInt(5) + 3, "Inseto", 55, 28),
            new Pokemon("Pidgey", random.nextInt(5) + 3, "Normal", 65, 30),
            new Pokemon("Bulbasaur", random.nextInt(5) + 3, "Planta", 80, 40)
        };
        
        Pokemon pokemonSelvagem = pokemonsFloresta[random.nextInt(pokemonsFloresta.length)];
        System.out.println("Um " + pokemonSelvagem.getNome() + " selvagem apareceu!");
        
        batalharPokemon(pokemonSelvagem);
    }
    
    private static void batalharPokemon(Pokemon pokemonSelvagem) {
        Pokemon meuPokemon = jogador.getPokemons().get(0); // Usa o primeiro Pokémon
        
        System.out.println("Você enviou " + meuPokemon.getNome() + "!");
        
        while (meuPokemon.getHp() > 0 && pokemonSelvagem.getHp() > 0) {
            System.out.println("\n" + meuPokemon.getNome() + " HP: " + meuPokemon.getHp());
            System.out.println(pokemonSelvagem.getNome() + " HP: " + pokemonSelvagem.getHp());
            
            System.out.println("1. Atacar");
            System.out.println("2. Tentar capturar");
            System.out.println("3. Fugir");
            
            System.out.print("Escolha uma ação: ");
            int acao = Integer.parseInt(scanner.nextLine());
            
            switch (acao) {
                case 1:
                    int dano = meuPokemon.atacar();
                    pokemonSelvagem.receberDano(dano);
                    System.out.println(meuPokemon.getNome() + " causou " + dano + " de dano!");
                    
                    if (pokemonSelvagem.getHp() > 0) {
                        int danoInimigo = pokemonSelvagem.atacar();
                        meuPokemon.receberDano(danoInimigo);
                        System.out.println(pokemonSelvagem.getNome() + " causou " + danoInimigo + " de dano!");
                    }
                    break;
                    
                case 2:
                    if (tentarCapturar(pokemonSelvagem)) {
                        System.out.println("Parabéns! Você capturou " + pokemonSelvagem.getNome() + "!");
                        jogador.adicionarPokemon(pokemonSelvagem);
                        jogador.adicionarPokedex(pokemonSelvagem.getNome());
                        return;
                    } else {
                        System.out.println("O Pokémon quebrou a Pokébola!");
                        int danoInimigo = pokemonSelvagem.atacar();
                        meuPokemon.receberDano(danoInimigo);
                        System.out.println(pokemonSelvagem.getNome() + " causou " + danoInimigo + " de dano!");
                    }
                    break;
                    
                case 3:
                    System.out.println("Você fugiu da batalha!");
                    return;
                    
                default:
                    System.out.println("Ação inválida!");
            }
            
            if (meuPokemon.getHp() <= 0) {
                System.out.println(meuPokemon.getNome() + " desmaiou!");
                System.out.println("Você perdeu a batalha!");
                break;
            }
            
            if (pokemonSelvagem.getHp() <= 0) {
                System.out.println(pokemonSelvagem.getNome() + " desmaiou!");
                System.out.println("Você venceu a batalha!");
                break;
            }
        }
    }
    
    private static boolean tentarCapturar(Pokemon pokemon) {
        // Chance de captura aumenta com HP baixo
        double chance = (double) pokemon.getHp() / pokemon.getHpMaximo();
        return random.nextDouble() > chance;
    }
    
    private static void irParaFazenda() {
        System.out.println("\n=== FAZENDINHA ===");
        System.out.println("Você está na fazendinha de berries!");
        System.out.println("1. Plantar berries");
        System.out.println("2. Colher berries");
        System.out.println("3. Alimentar Pokémon");
        
        System.out.print("Escolha uma opção: ");
        int opcao = Integer.parseInt(scanner.nextLine());
        
        switch (opcao) {
            case 1:
                System.out.println("Você plantou algumas berries! Volte mais tarde para colher.");
                jogador.adicionarBerries(3);
                break;
            case 2:
                int berries = jogador.colherBerries();
                System.out.println("Você colheu " + berries + " berries!");
                break;
            case 3:
                if (jogador.getBerries() > 0) {
                    System.out.println("Você alimentou seus Pokémon com berries!");
                    for (Pokemon p : jogador.getPokemons()) {
                        p.curar(20);
                    }
                    jogador.usarBerries(1);
                } else {
                    System.out.println("Você não tem berries suficientes!");
                }
                break;
        }
    }
    
    private static void verMeusPokemon() {
        System.out.println("\n=== MEUS POKÉMONS ===");
        if (jogador.getPokemons().isEmpty()) {
            System.out.println("Você ainda não tem Pokémon!");
        } else {
            for (int i = 0; i < jogador.getPokemons().size(); i++) {
                Pokemon p = jogador.getPokemons().get(i);
                System.out.println((i + 1) + ". " + p.getInfo());
            }
        }
    }
    
    private static void verPokedex() {
        System.out.println("\n=== POKÉDEX ===");
        System.out.println("Pokémon registrados: " + jogador.getPokedex().size() + "/151");
        for (String pokemon : jogador.getPokedex()) {
            System.out.println("- " + pokemon);
        }
    }
    
    private static void verInfoJogador() {
        System.out.println("\n=== INFORMAÇÕES DO JOGADOR ===");
        System.out.println(jogador.getInfo());
    }
    
}

// Classe Pokemon
class Pokemon {
    private String nome;
    private int nivel;
    private String tipo;
    private int hp;
    private int hpMaximo;
    private int ataque;
    
    public Pokemon(String nome, int nivel, String tipo, int hp, int ataque) {
        this.nome = nome;
        this.nivel = nivel;
        this.tipo = tipo;
        this.hp = hp;
        this.hpMaximo = hp;
        this.ataque = ataque;
    }
    
    public int atacar() {
        return (int) (ataque * (0.8 + Math.random() * 0.4)); // Dano variável
    }
    
    public void receberDano(int dano) {
        hp = Math.max(0, hp - dano);
    }
    
    public void curar(int quantidade) {
        hp = Math.min(hpMaximo, hp + quantidade);
    }
    
    public boolean estaVivo() {
        return hp > 0;
    }
    
    // Getters
    public String getNome() { return nome; }
    public int getNivel() { return nivel; }
    public String getTipo() { return tipo; }
    public int getHp() { return hp; }
    public int getHpMaximo() { return hpMaximo; }
    public int getAtaque() { return ataque; }
    
    public String getInfo() {
        return nome + " (Nv." + nivel + ") - " + tipo + " - HP: " + hp + "/" + hpMaximo;
    }
}

// Classe Jogador
class Jogador {
    private String nome;
    private String genero;
    private int idade;
    private String cidade;
    private List<Pokemon> pokemons;
    private List<String> pokedex;
    private int berries;
    
    public Jogador(String nome, String genero, int idade, String cidade) {
        this.nome = nome;
        this.genero = genero;
        this.idade = idade;
        this.cidade = cidade;
        this.pokemons = new ArrayList<>();
        this.pokedex = new ArrayList<>();
        this.berries = 0;
    }
    
    public void adicionarPokemon(Pokemon pokemon) {
        pokemons.add(pokemon);
    }
    
    public void adicionarPokedex(String nomePokemon) {
        if (!pokedex.contains(nomePokemon)) {
            pokedex.add(nomePokemon);
        }
    }
    
    public void adicionarBerries(int quantidade) {
        berries += quantidade;
    }
    
    public int colherBerries() {
        int colhidas = berries;
        berries = 0;
        return colhidas;
    }
    
    public void usarBerries(int quantidade) {
        berries = Math.max(0, berries - quantidade);
    }
    
    // Getters
    public String getNome() { return nome; }
    public String getGenero() { return genero; }
    public int getIdade() { return idade; }
    public String getCidade() { return cidade; }
    public List<Pokemon> getPokemons() { return pokemons; }
    public List<String> getPokedex() { return pokedex; }
    public int getBerries() { return berries; }
    
    public String getInfo() {
        return "Nome: " + nome + 
                "\nGênero: " + genero + 
                "\nIdade: " + idade + 
                "\nCidade: " + cidade + 
                "\nPokémon: " + pokemons.size() + 
                "\nBerries: " + berries;
    }
}