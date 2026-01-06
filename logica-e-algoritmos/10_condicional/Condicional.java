public class Condicional {

    public static void main(String[] args) {
        // Variável
        double nota = 6;

        // Condição
        if(nota >= 7){
            System.out.println("Aprovado(a)");
        } else if(nota >= 5){
            System.out.println("Em recuperação");
        } else {
            System.out.println("Reprovado(a)");
        }
    }
}