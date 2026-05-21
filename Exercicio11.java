import java.util.Random; //
import java.util.Scanner; //

public class Exercicio11 { //

    // EQUIPE 1: Sorteia um número aleatório de 1 a 100
    public static int sortearNumero() { //
        Random random = new Random(); // OCR corrigido: adicionei o sinal de igual
        return random.nextInt(100) + 1; //
    } 

    // EQUIPE 2: Lê o chute do jogador
    public static int lerPalpite(Scanner sc) { //
        System.out.print("Digite seu palpite: "); //
        return sc.nextInt(); //
    } 

    // EQUIPE 3: Verifica se o chute cravou o número exato
    public static boolean verificarAcerto(int palpite, int numeroSecreto) { //
        return palpite == numeroSecreto; //
    } 

    // EQUIPE 4: Dá uma dica se o jogador errou (dizendo se é maior ou menor)
    public static void mostrarDica(int palpite, int numeroSecreto) { //
        if (palpite < numeroSecreto) { //
            System.out.println("Dica: Tente um número MAIOR. ⬆️"); //
        } else { //
            System.out.println("Dica: Tente um número MENOR. ⬇️"); //
        } //
    } 

    // EQUIPE 5: Celebra a vitória e mostra quantas tentativas foram gastas
    public static void mostrarVitoria(int tentativas) { //
        System.out.println("\n🎉 PARABÉNS! Você acertou o número secreto!"); //
        System.out.println("Você precisou de " + tentativas + " tentativas."); //
    } 

    // O "gerente" main coordenando o jogo de adivinhação
    public static void main(String[] args) { //
        Scanner sc = new Scanner(System.in); //
        
        System.out.println("=== JOGO DE ADIVINHAÇÃO ==="); //
        System.out.println("Eu pensei em um número entre 1 e 100. Tente adivinhar!"); //
        System.out.println("-----------------------------------------------------"); //
        
        int numeroSecreto = sortearNumero(); //
        int tentativas = 0; //
        boolean acertou = false; //
        
        // O laço continua rodando ENQUANTO a variável acertou for FALSA
        while (!acertou) { //
            int palpite = lerPalpite(sc); //
            tentativas++; // Conta mais uma tentativa na conta do jogador
            
            if (verificarAcerto(palpite, numeroSecreto)) { //
                acertou = true; // Levanta a bandeira de vitória e quebra o laço while
                mostrarVitoria(tentativas); //
            } else { //
                mostrarDica(palpite, numeroSecreto); //
            } //
        } //
        
        sc.close(); //
    } //
}