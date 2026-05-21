public class Exercicio2 { 

    // EQUIPE 1: Essa função faz a conta, mas NÃO imprime nada. 
    // Ela usa o 'return' para DEVOLVER o resultado para quem a chamou.
    public static int somar(int a, int b) {
        return a + b;
    }
    
    // EQUIPE 2: Essa função não faz contas. Ela só RECEBE um número (resultado)
    // e tem o trabalho exclusivo de formatar e mostrar na tela.
    public static void mostrarResultado(int resultado) {
        System.out.println("Resultado da soma: " + resultado);
    }

    // O nosso "gerente" main orchestrando tudo de dentro da classe!
    public static void main(String[] args) {
        
        // O main pede para a equipe 1 somar 10 e 20 e guarda a resposta
        int resultado = somar(10, 20);
        
        // Depois, o main manda essa resposta para a equipe 2 imprimir
        mostrarResultado(resultado);
        
    }
}