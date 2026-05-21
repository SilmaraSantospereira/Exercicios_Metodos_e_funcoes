import java.util.Random; //
import java.util.Scanner; //

public class Exercicio15 { //

    // EQUIPE 1: Abertura do jogo
    public static void iniciarJogo() { //
        System.out.println("\n=== JOGO DE BATALHA ==="); // OCR corrigido: título limpo
        System.out.println("Derrote o monstro para vencer."); //
        System.out.println("------------------------------"); //
    } //

    // EQUIPE 2: Menu de combate
    public static void mostrarMenu() { //
        System.out.println("\nO que você deseja fazer?"); //
        System.out.println("1 - Atacar ⚔️"); //
        System.out.println("2 - Curar 🧪"); //
        System.out.println("3 - Ver status 📊"); //
    } //

    // EQUIPE 3: Ler a decisão do jogador
    public static int lerOpcao(Scanner sc) { //
        System.out.print("Escolha: "); //
        return sc.nextInt(); //
    } //

    // EQUIPE 4: Sorteia o dano do herói (entre 5 e 20)
    public static int atacar() { //
        Random random = new Random(); //
        return random.nextInt(16) + 5; //
    } //

    // EQUIPE 5: Sorteia o dano do monstro (entre 5 e 15)
    public static int receberDano() { //
        Random random = new Random(); // OCR corrigido: sinal de igual adicionado
        return random.nextInt(11) + 5; //
    } //

    // EQUIPE 6: Poção mágica do herói
    public static int curar(int vida) { //
        vida = vida + 15; // OCR corrigido: sinal de igual adicionado
        if (vida > 100) { //
            vida = 100; //
        } //
        return vida; //
    } //

    // EQUIPE 7: Mostra as barras de vida
    public static void mostrarStatus(int vidaJogador, int vidaMonstro) { //
        System.out.println("------------------------------"); //
        System.out.println("❤️ Vida do jogador: " + vidaJogador); //
        System.out.println("👹 Vida do monstro: " + vidaMonstro); //
        System.out.println("------------------------------"); //
    } //

    // EQUIPES 8 e 9: Os juízes da partida
    public static boolean verificarVitoria(int vidaMonstro) { //
        return vidaMonstro <= 0; //
    } //
    public static boolean verificarDerrota(int vidaJogador) { //
        return vidaJogador <= 0; //
    } //

    // EQUIPE 10: Tela final
    public static void encerrarJogo(boolean venceu) { //
        System.out.println("\n=============================="); //
        if (venceu) { //
            System.out.println("🏆 VOCÊ VENCEU! O monstro foi derrotado!"); //
        } else { //
            System.out.println("☠️ VOCÊ PERDEU! O herói caiu em combate."); //
        } //
        System.out.println("==============================\n"); //
    } //

    // O "gerente" main conduzindo o motor do jogo
    public static void main(String[] args) { //
        Scanner sc = new Scanner(System.in); //
        
        int vidaJogador = 100; //
        int vidaMonstro = 80; //
        
        iniciarJogo(); //
        
        // O laço de combate! Só para se alguém morrer (vida chegar a zero)
        while (vidaJogador > 0 && vidaMonstro > 0) { // OCR corrigido: > 0 adicionado no jogador
            
            mostrarMenu(); //
            int opcao = lerOpcao(sc); // OCR corrigido: sinal de igual adicionado
            System.out.println(); // Quebra de linha visual
            
            // JOGADOR ATACA
            if (opcao == 1) { //
                int danoJogador = atacar(); // OCR corrigido: declaração e igualdade
                vidaMonstro = vidaMonstro - danoJogador; // OCR corrigido: matemática do dano
                System.out.println("⚔️ Você atacou e causou " + danoJogador + " de dano!"); //
                
                // Se o monstro sobreviveu, ele ataca de volta!
                if (!verificarVitoria(vidaMonstro)) { //
                    int danoMonstro = receberDano(); //
                    vidaJogador = vidaJogador - danoMonstro; // OCR corrigido: matemática do dano
                    System.out.println("💥 O monstro contra-atacou e causou " + danoMonstro + " de dano!"); //
                } //
                
            // JOGADOR TOMA POÇÃO
            } else if (opcao == 2) { //
                vidaJogador = curar(vidaJogador); // OCR corrigido: sinal de igual adicionado
                System.out.println("🧪 Você bebeu uma poção e recuperou vida."); //
                
                // O monstro não perdoa e ataca enquanto o herói bebe a poção!
                int danoMonstro = receberDano(); //
                vidaJogador = vidaJogador - danoMonstro; //
                System.out.println("💥 O monstro aproveitou a distração e causou " + danoMonstro + " de dano!"); //
                
            // JOGADOR OLHA O STATUS
            } else if (opcao == 3) { //
                mostrarStatus(vidaJogador, vidaMonstro); //
                
            // JOGADOR DIGITA ERRADO
            } else { //
                System.out.println("⚠️ Opção inválida. Você tropeçou e perdeu a vez!"); //
            } //
        } //
        
        // O laço acabou! Hora de descobrir quem sobreviveu.
        boolean venceu = verificarVitoria(vidaMonstro); // OCR corrigido: sinal de igual adicionado
        encerrarJogo(venceu); //
        
        sc.close(); //
    } //
}