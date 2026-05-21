import java.util.Scanner;

public class Exercicio8 { 

    // EQUIPE 1: Responsável por ler o nome
    public static String lerNome(Scanner scanner) {
        System.out.print("Nome: ");
        return scanner.nextLine();
    }

    // EQUIPE 2: Responsável por ler a idade (número inteiro)
    public static int lerIdade(Scanner scanner) {
        System.out.print("Idade: ");
        return scanner.nextInt();
    }

    // EQUIPE 3: Responsável por ler a cidade com a "trava de segurança"
    public static String lerCidade(Scanner scanner) {
        // Limpa o "Enter" deixado pelo nextInt da idade
        scanner.nextLine(); 
        
        System.out.print("Cidade: ");
        return scanner.nextLine();
    }

    // EQUIPE 4: Apenas exibe o resumo final
    public static void mostrarResumo(String nome, int idade, String cidade) {
        System.out.println("\n--- RESUMO DO CADASTRO ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Cidade: " + cidade);
    }

    // O "gerente" main coordenando a coleta de dados
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE CADASTRO ===");
        
        String nome = lerNome(scanner);
        int idade = lerIdade(scanner);
        String cidade = lerCidade(scanner);
        
        mostrarResumo(nome, idade, cidade);
        
        scanner.close();
    }
}