import java.util.Random; 
import java.util.Scanner; 

public class Exercicio12 { 

    // EQUIPE 1: Exibe as opções de jogada na tela
    public static void mostrarMenu() { 
        System.out.println("=== JOKEMPÔ ==="); 
        System.out.println("1 - Pedra 🪨"); 
        System.out.println("2 - Papel 📄"); 
        System.out.println("3 - Tesoura ✂️"); 
    } 

    // EQUIPE 2: O computador "pensa" na jogada dele (número de 1 a 3)
    public static int jogadaComputador() { 
        Random random = new Random(); 
        return random.nextInt(3) + 1; 
    } 

    // EQUIPE 3: Lê a jogada do usuário
    public static int jogadaJogador(Scanner sc) { 
        System.out.print("\nEscolha sua jogada (1, 2 ou 3): "); 
        return sc.nextInt(); 
    } 

    // EQUIPE 4: Traduz o número digitado para a palavra correspondente
    public static String converterJogada(int jogada) { 
        if (jogada == 1) { 
            return "Pedra"; 
        } else if (jogada == 2) { 
            return "Papel"; 
        } else if (jogada == 3) { 
            return "Tesoura"; 
        } else { 
            return "Inválida"; 
        } 
    } 

    // EQUIPE 5: Analisa as regras do jogo para ver quem ganhou
    public static String verificarVencedor(int jogador, int computador) { 
        if (jogador == computador) { 
            return "Empate! 🤝"; 
        } 
        
        // Regras de vitória do jogador (Corrigidas do documento original!):
        // Pedra (1) ganha de Tesoura (3)
        // Papel (2) ganha de Pedra (1)
        // Tesoura (3) ganha de Papel (2)
        if ((jogador == 1 && computador == 3) || 
            (jogador == 2 && computador == 1) || 
            (jogador == 3 && computador == 2)) { 
            return "Você venceu! 🏆"; 
        } 
        
        // Se não foi empate e o jogador não ganhou, então o computador ganhou!
        return "Computador venceu! 🤖"; 
    } 

    // EQUIPE 6: Exibe o placar final
    public static void mostrarResultado(int jogador, int computador, String resultado) { 
        System.out.println("\n--- RESULTADO FINAL ---"); 
        System.out.println("Sua jogada: " + converterJogada(jogador)); 
        System.out.println("Jogada do Computador: " + converterJogada(computador)); 
        System.out.println("Veredito: " + resultado); 
    } 

    // O "gerente" main coordenando a partida inteira
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        mostrarMenu(); 
        int jogador = jogadaJogador(sc); 
        
        // Trava de segurança caso o usuário digite um número fora do menu
        if (jogador < 1 || jogador > 3) {
            System.out.println("❌ Jogada inválida! Reinicie o jogo e digite 1, 2 ou 3.");
        } else {
            int computador = jogadaComputador(); 
            String resultado = verificarVencedor(jogador, computador); 
            mostrarResultado(jogador, computador, resultado); 
        }
        
        sc.close(); 
    } 
}