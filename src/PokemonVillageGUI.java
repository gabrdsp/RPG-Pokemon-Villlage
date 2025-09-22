import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class PokemonVillageGUI extends JFrame {
    private Jogador jogador;
    private JLabel areaTexto;
    private JLabel spriteLabel;
    private JPanel painelOpcoes;

    private Random random = new Random();

    public PokemonVillageGUI() {
        setTitle("Pokémon Village");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Texto principal
        areaTexto = new JLabel("Bem-vindo ao Pokémon Village!");
        areaTexto.setHorizontalAlignment(SwingConstants.CENTER);
        areaTexto.setFont(new Font("Arial", Font.BOLD, 18));
        add(areaTexto, BorderLayout.NORTH);

        // Sprite
        spriteLabel = new JLabel();
        spriteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(spriteLabel, BorderLayout.CENTER);

        // Painel de opções
        painelOpcoes = new JPanel();
        painelOpcoes.setLayout(new GridLayout(0, 1, 10, 10));
        add(painelOpcoes, BorderLayout.SOUTH);

        // Criar personagem
        criarPersonagem();
        mostrarMenuPrincipal();
    }

    // Tela de criação de personagem
    private void criarPersonagem() {
        String nome = JOptionPane.showInputDialog(this, "Digite seu nome:");
        String genero = JOptionPane.showInputDialog(this, "Garoto ou Garota? (M/F):");
        int idade = Integer.parseInt(JOptionPane.showInputDialog(this, "Digite sua idade:"));

        jogador = new Jogador(nome, genero, idade, "Cidade de Girassol");
        JOptionPane.showMessageDialog(this, "Personagem criado com sucesso!\nBem-vindo(a) " + nome);
    }

    // Mostra texto principal
    private void mostrarTexto(String texto) {
        areaTexto.setText(texto);
    }

    // Mostra imagem (sprite do Pokémon)
    private void mostrarSprite(String caminho) {
        ImageIcon icon = new ImageIcon(caminho);
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        spriteLabel.setIcon(new ImageIcon(img));
    }

    // Menu principal
    private void mostrarMenuPrincipal() {
        painelOpcoes.removeAll();

        JButton laboratorio = new JButton("Ir para o Laboratório");
        laboratorio.addActionListener(e -> laboratorioProfessor());

        JButton lago = new JButton("Ir para o Lago");
        lago.addActionListener(e -> irParaLago());

        JButton floresta = new JButton("Ir para a Floresta");
        floresta.addActionListener(e -> irParaFloresta());

        JButton fazenda = new JButton("Ir para a Fazendinha");
        fazenda.addActionListener(e -> irParaFazenda());

        JButton meusPokemons = new JButton("Ver Meus Pokémon");
        meusPokemons.addActionListener(e -> verMeusPokemon());

        JButton sair = new JButton("Sair do Jogo");
        sair.addActionListener(e -> System.exit(0));

        painelOpcoes.add(laboratorio);
        painelOpcoes.add(lago);
        painelOpcoes.add(floresta);
        painelOpcoes.add(fazenda);
        painelOpcoes.add(meusPokemons);
        painelOpcoes.add(sair);

        painelOpcoes.revalidate();
        painelOpcoes.repaint();
    }

    // Laboratório do Professor
    private void laboratorioProfessor() {
        if (jogador.getPokemons().isEmpty()) {
            String[] iniciais = {"Cyndaquil", "Chikorita", "Totodile"};
            String escolha = (String) JOptionPane.showInputDialog(
                    this,
                    "Escolha seu Pokémon inicial:",
                    "Pokémon Inicial",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    iniciais,
                    iniciais[0]
            );

            if (escolha != null) {
                Pokemon inicial = new Pokemon(escolha, 5, "Normal");
                jogador.capturarPokemon(inicial);
                mostrarTexto("Você escolheu " + inicial.getNome() + "!");
                mostrarSprite("assets/pokemons/" + escolha + ".png");
            }
        } else {
            mostrarTexto("Professor Cerejeira: Continue sua jornada, " + jogador.getNome() + "!");
        }
    }

    // Ir para o Lago
    private void irParaLago() {
        if (jogador.getPokemons().isEmpty()) {
            mostrarTexto("Você precisa de um Pokémon primeiro!");
            return;
        }

        String[] pokemons = {"Totodile", "Marill", "Wooper", "Psyduck"};
        String nomePokemon = pokemons[random.nextInt(pokemons.length)];
        iniciarBatalha(nomePokemon);
    }

    // Ir para a Floresta
    private void irParaFloresta() {
        if (jogador.getPokemons().isEmpty()) {
            mostrarTexto("Você precisa de um Pokémon primeiro!");
            return;
        }

        String[] pokemons = {"Pikachu", "Caterpie", "Weedle", "Pidgey", "Bulbasaur"};
        String nomePokemon = pokemons[random.nextInt(pokemons.length)];
        iniciarBatalha(nomePokemon);
    }

    // Fazendinha
    private void irParaFazenda() {
        mostrarTexto("Você visitou a fazendinha e encontrou algumas berries!");
        jogador.adicionarBerries(3);
    }

    // Ver Pokémon do Jogador
    private void verMeusPokemon() {
        if (jogador.getPokemons().isEmpty()) {
            mostrarTexto("Você ainda não possui Pokémon!");
        } else {
            StringBuilder sb = new StringBuilder("<html>Meus Pokémon:<br>");
            for (Pokemon p : jogador.getPokemons()) {
                sb.append("- ").append(p.getNome()).append(" (Nv.").append(p.getNivel()).append(")<br>");
            }
            sb.append("</html>");
            mostrarTexto(sb.toString());
        }
    }

    // Iniciar batalha com Pokémon selvagem
    private void iniciarBatalha(String nomePokemon) {
        Pokemon selvagem = new Pokemon(nomePokemon, 5, "Normal");
        Batalha batalha = new Batalha(jogador, selvagem);

        mostrarSprite("assets/pokemons/" + nomePokemon + ".png");
        mostrarTexto(batalha.iniciar());

        painelOpcoes.removeAll();

        JButton atacar = new JButton("Atacar");
        atacar.addActionListener(e -> mostrarTexto(batalha.atacar()));

        JButton capturar = new JButton("Capturar");
        capturar.addActionListener(e -> {
            String msg = batalha.capturar();
            mostrarTexto(msg);
            if (msg.contains("capturou")) {
                mostrarMenuPrincipal();
            }
        });

        JButton fugir = new JButton("Fugir");
        fugir.addActionListener(e -> {
            mostrarTexto(batalha.fugir());
            mostrarMenuPrincipal();
        });

        painelOpcoes.add(atacar);
        painelOpcoes.add(capturar);
        painelOpcoes.add(fugir);

        painelOpcoes.revalidate();
        painelOpcoes.repaint();
    }

    // Main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PokemonVillageGUI().setVisible(true));
    }
}
