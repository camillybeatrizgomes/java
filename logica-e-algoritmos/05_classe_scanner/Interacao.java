import java.util.Scanner;

public class Interacao {
    public static void main(String[] args) {
        // Criar um objeto Scanner para ler a entrada do usuário
        Scanner obj = new Scanner(System.in);
        // Solicitar o nome do usuário
        System.out.println("Qual é o seu nome? ");
        String nome = obj.nextLine();
        // Solicitar a idade do usuário
        System.out.println("Qual é a sua idade? ");
        int idade = obj.nextInt();
        // Finalizar a interação
        obj.close();
        // Concatenar o nome e a idade em uma mensagem
        System.out.println("Olá " + nome + ", você tem " + idade + " anos.");
    }
}
