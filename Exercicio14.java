import java.util.Scanner; //

public class Exercicio14 { //

    // EQUIPE 1: Exibe o painel do banco
    public static void mostrarMenu() { //
        System.out.println("\n=== CAIXA ELETRÔNICO ==="); //
        System.out.println("1 - Depositar"); //
        System.out.println("2 - Sacar"); //
        System.out.println("3 - Consultar saldo"); //
        System.out.println("0 - Encerrar"); //
    } //

    // EQUIPE 2: Lida com a entrada de dinheiro no cofre
    public static double depositar(double saldo, double valor) { //
        return saldo + valor; //
    } //

    // EQUIPE 3: Lida com a saída de dinheiro (com trava de segurança)
    public static double sacar(double saldo, double valor) { //
        if (valor > saldo) { //
            System.out.println("❌ Saldo insuficiente."); //
            return saldo; //
        } //
        return saldo - valor; // OCR corrigido: sinal de menos adicionado
    } //

    // EQUIPE 4: Exibe o extrato
    public static void consultarSaldo(double saldo) { //
        System.out.println("💰 Saldo: R$ " + saldo); //
    } //

    // EQUIPE 5: Mensagem de despedida
    public static void encerrarSistema() { //
        System.out.println("👋 Sistema encerrado. O Banco Fatec agradece a preferência!"); //
    } //

    // EQUIPE 6: Uma função utilitária só para ler os valores de dinheiro digitados
    public static double lerValor(Scanner sc) { //
        System.out.print("Digite o valor: R$ "); //
        return sc.nextDouble(); //
    } //

    // O "gerente" main coordenando o fluxo contínuo do caixa
    public static void main(String[] args) { //
        Scanner sc = new Scanner(System.in); //
        
        double saldo = 1000.0; // O cliente começa com R$ 1000
        int opcao; // Declaramos a opção de fora do laço para o 'while' conseguir enxergá-la no final
        
        // O famoso 'DO-WHILE': Faça tudo isso, e repita enquanto a opção não for zero!
        do { //
            mostrarMenu(); //
            System.out.print("Escolha uma opção: "); //
            opcao = sc.nextInt(); // OCR corrigido: sinal de igual adicionado
            
            System.out.println(); // Quebra de linha visual
            
            if (opcao == 1) { //
                double valor = lerValor(sc); // OCR corrigido: sinal de igual adicionado
                saldo = depositar(saldo, valor); // OCR corrigido: sinal de igual adicionado
                System.out.println("✅ Depósito realizado!"); //
                
            } else if (opcao == 2) { // OCR corrigido: == 2 em vez de = 2
                double valor = lerValor(sc); // OCR corrigido
                saldo = sacar(saldo, valor); // OCR corrigido
                
            } else if (opcao == 3) { //
                consultarSaldo(saldo); //
                
            } else if (opcao == 0) { //
                encerrarSistema(); //
                
            } else { //
                System.out.println("⚠️ Opção inválida. Tente novamente."); //
            } //
            
        } while (opcao != 0); // OCR corrigido: != 0 em vez de l=0
        
        sc.close(); //
    } //
}