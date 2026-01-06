public class Concatenacao {
    public static void main(String[] args) {
        String nome = "Camilly";
        int idade = 22;

        // Concatenação
        System.out.println("Olá " + nome +", você tem " + idade + " anos.");
        // Concatenação com String.format
        System.out.println(String.format("Olá %s, você tem %s anos.", nome, idade));
    }
}
