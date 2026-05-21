public class Exercicio1 { 

    // EQUIPE 1: Função especializada apenas em desenhar o cabeçalho
    public static void mostrarTitulo() {
        System.out.println("===============");
        System.out.println("   SISTEMA");
        System.out.println("===============");
    }

    // EQUIPE 2: Função especializada apenas em exibir as opções
    public static void mostrarMenu() {
        System.out.println("1 - Entrar");
        System.out.println("2 - Sair");
    }

    // O 'main' é o gerente: ele não faz o trabalho pesado, ele apenas CHAMA as funções!
    public static void main(String[] args) {
        
        // O Java lê essa linha, "pula" lá para a função mostrarTitulo, executa e volta
        mostrarTitulo(); 
        
        // Em seguida, ele "pula" para a função mostrarMenu, executa e volta
        mostrarMenu(); 
        
    }
}