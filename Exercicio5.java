import java.util.Scanner;

public class Exercicio5 { 

    // EQUIPE 1: Cuida apenas de mostrar o painel visual
    public static void mostrarMenu() {
        System.out.println("\n=== CALCULADORA ORGANIZADA ===");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
    }

    // EQUIPE 2: Especialista em ler os números digitados
    public static double lerNumero(Scanner scanner) {
        System.out.print("Digite um número: ");
        return scanner.nextDouble();
    }

    // EQUIPES DE MATEMÁTICA: Cada uma faz apenas uma operação!
    public static double somar(double a, double b) { 
        return a + b; 
    }
    
    public static double subtrair(double a, double b) { 
        return a - b; 
    }
    
    public static double multiplicar(double a, double b) { 
        return a * b; 
    }
    
    public static double dividir(double a, double b) {
        // Trava de segurança: na matemática não existe divisão por zero!
        if (b == 0) {
            System.out.println("Erro: divisão por zero.");
            return 0;
        }
        return a / b;
    }

    // O "gerente" main orchestrando a calculadora
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        mostrarMenu();
        System.out.print("Escolha uma opção (1 a 4): ");
        int opcao = scanner.nextInt();
        
        System.out.println("\n--- INSERINDO OS VALORES ---");
        double n1 = lerNumero(scanner);
        double n2 = lerNumero(scanner);
        
        System.out.println("\n--- RESULTADO FINAL ---");
        
        // O gerente decide qual equipe matemática chamar com base na opção escolhida
        if (opcao == 1) {
            System.out.println("Resultado da Soma: " + somar(n1, n2));
        } else if (opcao == 2) {
            System.out.println("Resultado da Subtração: " + subtrair(n1, n2));
        } else if (opcao == 3) {
            System.out.println("Resultado da Multiplicação: " + multiplicar(n1, n2));
        } else if (opcao == 4) {
            System.out.println("Resultado da Divisão: " + dividir(n1, n2));
        } else {
            System.out.println("Opção inválida. Tente novamente.");
        }
        
        scanner.close();
    }
}