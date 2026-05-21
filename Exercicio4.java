import java.util.Scanner;

public class Exercicio4 { 

    // EQUIPE 1: Lê a nota e devolve para o gerente
    public static double lerNota(Scanner scanner) {
        System.out.print("Digite a nota: ");
        return scanner.nextDouble();
    }

    // EQUIPE 2: Faz a matemática da média
    public static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    // EQUIPE 3: Analisa a média e decide a situação do aluno
    public static String verificarSituacao(double media) {
        if (media >= 6) {
            return "Aprovado";
        } else if (media >= 4) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    // EQUIPE 4: Exibe o boletim final na tela
    public static void mostrarResultado(double media, String situacao) {
        System.out.println("\n--- BOLETIM FINAL ---");
        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao);
    }

    // O "gerente" main coordenando o fluxo na ordem correta
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE NOTAS ===");
        
        // Passo 1: O main pede para a equipe 1 ler as três notas
        double n1 = lerNota(scanner);
        double n2 = lerNota(scanner);
        double n3 = lerNota(scanner);
        
        // Passo 2: Manda as três notas para a equipe 2 calcular a média
        double media = calcularMedia(n1, n2, n3);
        
        // Passo 3: Manda a média para a equipe 3 verificar a situação
        String situacao = verificarSituacao(media);
        
        // Passo 4: Manda as informações finais para a equipe 4 imprimir
        mostrarResultado(media, situacao);
        
        scanner.close();
    }
}