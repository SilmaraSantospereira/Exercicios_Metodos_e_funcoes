import java.util.Scanner; // [cite: 155]

public class Exercicio6 { 

    // EQUIPE 1: Lê o número que o usuário deseja calcular [cite: 157, 158]
    public static int lerNumero(Scanner scanner) {
        System.out.print("Digite um número para ver a tabuada: ");
        return scanner.nextInt();
    }

    // EQUIPE 2: Especialista em montar e formatar apenas UMA linha da tabuada [cite: 159]
    public static void mostrarLinha(int numero, int multiplicador) {
        int resultado = numero * multiplicador; // Matemática reconstruída
        System.out.println(numero + " x " + multiplicador + " = " + resultado); // Formatação reconstruída
    }

    // EQUIPE 3: O coordenador do laço 'for' que chama a Equipe 2 dez vezes [cite: 163]
    public static void exibirTabuada(int numero) {
        System.out.println("\n--- TABUADA DO " + numero + " ---");
        for (int i = 1; i <= 10; i++) { // [cite: 164]
            mostrarLinha(numero, i); // 
        }
    }

    // O "gerente" main coordenando o fluxo principal [cite: 168]
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // [cite: 169]
        
        System.out.println("=== TABUADA MODULAR ===");
        
        int numero = lerNumero(scanner); // [cite: 170, 171]
        exibirTabuada(numero); // [cite: 172]
        
        scanner.close(); // [cite: 173]
    }
}