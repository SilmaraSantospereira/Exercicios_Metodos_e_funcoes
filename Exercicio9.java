import java.util.Scanner; // [cite: 241]

public class Exercicio9 { // [cite: 242]

    // EQUIPE 1: Apenas exibe a interface do caixa eletrônico
    public static void mostrarMenu() { // [cite: 243]
        System.out.println("\n=== BANCO FATEC ===");
        System.out.println("1 - Depositar"); // [cite: 245]
        System.out.println("2 - Sacar"); // [cite: 247]
        System.out.println("3 - Consultar saldo"); // [cite: 249]
    }

    // EQUIPE 2: Processa a entrada de dinheiro
    public static double depositar(double saldo, double valor) { // [cite: 251]
        return saldo + valor; // [cite: 252]
    }

    // EQUIPE 3: Processa a saída de dinheiro com uma trava de segurança
    public static double sacar(double saldo, double valor) { // [cite: 254]
        if (valor > saldo) { // [cite: 255]
            System.out.println("❌ Saldo insuficiente para esta operação."); // [cite: 256]
            return saldo; // Devolve o saldo intacto, sem descontar nada [cite: 257]
        }
        return saldo - valor; // Matemática corrigida: desconta o valor do saldo 
    }

    // EQUIPE 4: Responsável por imprimir o extrato
    public static void consultarSaldo(double saldo) { // [cite: 261]
        System.out.println("💰 Saldo atual: R$ " + saldo); // [cite: 261]
    }

    // O "gerente" main coordenando o cliente no banco
    public static void main(String[] args) { // [cite: 263]
        Scanner scanner = new Scanner(System.in); // [cite: 264]
        
        // O cliente já começa com um brinde de 1000 reais na conta!
        double saldo = 1000.0; // [cite: 265]
        
        mostrarMenu(); // [cite: 269]
        System.out.print("Escolha a operação desejada: "); // [cite: 270]
        int opcao = scanner.nextInt(); // [cite: 271, 272]
        
        System.out.println(); // Quebra de linha para ficar organizado
        
        // O gerente decide qual equipe acionar com base na escolha do cliente
        if (opcao == 1) { // [cite: 273]
            System.out.print("Valor do depósito: R$ "); // [cite: 274]
            double valor = scanner.nextDouble(); // [cite: 274]
            saldo = depositar(saldo, valor); // Atualiza o saldo no cofre [cite: 275]
            
        } else if (opcao == 2) { // [cite: 276]
            System.out.print("Valor do saque: R$ "); // [cite: 278]
            double valor = scanner.nextDouble(); // [cite: 278]
            saldo = sacar(saldo, valor); // Atualiza o saldo no cofre [cite: 278]
        }
        
        // No final de qualquer operação (ou se ele só quiser consultar), mostra o saldo
        consultarSaldo(saldo); // [cite: 279]
        
        scanner.close(); // [cite: 280]
    }
}