import java.util.Scanner;

public class Exercicio3 { 

    // Função responsável apenas por interagir com o utilizador e ler o dado
    public static int lerNumero(Scanner scanner) {
        System.out.print("Digite um número inteiro: ");
        return scanner.nextInt();
    }

    // Função responsável apenas pela regra de negócio (validação matemática)
    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    // Função responsável apenas por exibir o resultado final formatado no ecrã
    public static void mostrarResultado(boolean par) {
        if (par) {
            System.out.println("✅ O número digitado é PAR!");
        } else {
            System.out.println("❌ O número digitado é ÍMPAR!");
        }
    }

    // O 'main' coordena o fluxo de trabalho passo a passo
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== VALIDADOR DE NÚMEROS PARES ===");
        
        // Passo 1: Ler o número
        int numero = lerNumero(scanner);
        
        // Passo 2: Analisar se é par
        boolean par = ehPar(numero);
        
        // Passo 3: Imprimir o resultado
        mostrarResultado(par);
        
        scanner.close();
    }
}