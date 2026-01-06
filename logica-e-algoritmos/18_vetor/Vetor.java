public class Vetor {

    public static void main(String[] args) {
        // Vetor (array)
        String[] nomes = {"Camilly", "Beatriz", "Lucas", "Gabriela"};

        // Exibir os dados
        System.out.println(nomes[0]); // Exibi o primeiro nome

        for (int indice = 0; indice < 4; indice++) {
            System.out.println(nomes[indice]);
        }
    }
}