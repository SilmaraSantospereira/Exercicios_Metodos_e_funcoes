import java.util.Scanner;

public class Exercicio10 { 

    // EQUIPE 1: Responsável por ler o nome de usuário
    public static String lerUsuario(Scanner scanner) { 
        System.out.print("Usuário: "); 
        return scanner.nextLine(); 
    } 

    // EQUIPE 2: Responsável por ler a senha
    public static String lerSenha(Scanner scanner) { 
        System.out.print("Senha: "); 
        return scanner.nextLine(); 
    } 

    // EQUIPE 3: O "segurança" da porta
    public static boolean validarAcesso(String usuarioDigitado, String senhaDigitada) { 
        // Usamos o .equals para comparar textos de forma segura!
        return usuarioDigitado.equals("admin") && senhaDigitada.equals("123"); 
    } 

    // EQUIPE 4: Imprime o veredito na tela
    public static void exibirVeredito(boolean acessoLiberado) { 
        if (acessoLiberado) { 
            System.out.println("✅ Login realizado com sucesso. Bem-vindo!"); 
        } else { 
            System.out.println("❌ Usuário ou senha inválidos. Acesso negado."); 
        } 
    } 

    // O "gerente" main coordenando a tentativa de acesso
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        System.out.println("=== TELA DE LOGIN ==="); 
        
        // Coletando os dados
        String user = lerUsuario(sc); 
        String pass = lerSenha(sc); 
        
        // Enviando para a validação
        boolean liberado = validarAcesso(user, pass); 
        
        // Exibindo o resultado final
        exibirVeredito(liberado); 
        
        sc.close(); 
    } 
}