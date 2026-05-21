public class Exercicio7 { 

    // EQUIPE 1: Apenas imprime todos os números de 1 a 100
    public static void mostrarNumeros() {
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // Quebra a linha no final
    }

    // EQUIPE 2: Imprime de 1 a 100, mas filtra apenas os PARES
    public static void mostrarPares() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // EQUIPE 3: Imprime de 1 a 100, mas filtra apenas os ÍMPARES
    public static void mostrarImpares() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // O "gerente" main apenas aciona as três equipes na ordem desejada
    public static void main(String[] args) {
        
        System.out.println("=== TODOS OS NÚMEROS ===");
        mostrarNumeros();
        
        System.out.println("\n=== NÚMEROS PARES ===");
        mostrarPares();
        
        System.out.println("\n=== NÚMEROS ÍMPARES ===");
        mostrarImpares();
        
    }
}