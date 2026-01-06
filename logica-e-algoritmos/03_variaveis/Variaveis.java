/*
 *          Regras de nomeação de variáveis:
 * 1. Não pode conter caracteres especiais, exceto o underline (_).
 * 2. Não pode utilizar espaços.
 * 3. Não pode iniciar com números.
 * 4. Não pode iniciar com letras maiúsculas.
 * 5. Não pode utilizar palavras reservadas da linguagem. Exemplo: public, class, void, etc.
 */

public class Variaveis {
    public static void main(String[] args) {

        // Declaração de variáveis
        String nome = "Camilly";
        char letra = 'C';
        int idade = 22;
        double altura = 1.63;
        boolean estuda = true;

        // Exibição das variáveis
        System.out.println("Nome: " + nome);
        System.out.println("Letra: " + letra);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Está estudando?: " + estuda);
        
    }
}
