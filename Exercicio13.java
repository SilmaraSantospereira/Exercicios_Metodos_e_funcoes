import java.util.Scanner; //

public class Exercicio13 { //

    // EQUIPE 1: Cria o herói
    public static String criarPersonagem(Scanner sc) { //
        System.out.print("Digite o nome do seu herói: "); //
        return sc.nextLine(); //
    } //

    // EQUIPE 2: Mostra o painel de vida
    public static void mostrarStatus(String nome, int vida) { //
        System.out.println("-------------------------"); //
        System.out.println("Herói: " + nome); // OCR corrigido: aspas fechadas corretamente
        System.out.println("❤️ Vida atual: " + vida + " HP"); //
        System.out.println("-------------------------"); //
    } //

    // EQUIPE 3: Calcula a força do ataque inimigo
    public static int atacar() { //
        return 10; // Dano fixo de 10 pontos
    } //

    // EQUIPE 4: Faz a matemática de perder vida ao apanhar
    public static int receberDano(int vida, int dano) { //
        vida = vida - dano; // OCR corrigido: reinserido o sinal de igual e de menos
        if (vida < 0) { //
            vida = 0; // Trava de segurança: a vida não pode ficar negativa
        } //
        return vida; //
    } //

    // EQUIPE 5: A poção de cura
    public static int curar(int vida) { //
        vida = vida + 15; // OCR corrigido: adicionado o sinal de igual
        if (vida > 100) { //
            vida = 100; // Trava de segurança: a vida máxima é 100
        } //
        return vida; //
    } //

    // O "gerente" main conduzindo a história do jogo
    public static void main(String[] args) { //
        Scanner sc = new Scanner(System.in); //
        
        System.out.println("=== AVENTURA RPG ==="); //
        
        // Inicializando o jogo
        String nome = criarPersonagem(sc); //
        int vida = 100; // Começa com a vida cheia
        
        System.out.println("\n🎮 O jogo começou!"); //
        mostrarStatus(nome, vida); //
        
        // Simulando uma batalha
        System.out.println("\n⚠️ Um monstro selvagem apareceu e atacou!"); //
        int dano = atacar(); //
        vida = receberDano(vida, dano); // O herói toma o dano
        
        System.out.println("Após receber o golpe:"); //
        mostrarStatus(nome, vida); //
        
        // Simulando o uso de um item de cura
        System.out.println("\n🧪 O herói bebeu uma poção mágica!"); //
        vida = curar(vida); //
        
        System.out.println("Após a cura:"); //
        mostrarStatus(nome, vida); //
        
        sc.close(); //
    } //
}