public class Matriz {
    public static void main(String[] args) {
        // Matriz
        String[][] clientes = {
            {"Camilly", "Recife"},
            {"Caio", "Salvador"},
            {"Júlia", "São Paulo"}
        };
        // Exibir os dados
        System.out.println(clientes[1][0]); // Exibi o valor da segunda linha e primeira coluna
        // Exibir todos os dados
        for (int indice = 0; indice < 3; indice++) {
            System.out.println("Nome: "+ clientes[indice][0]);
            System.out.println("Cidade: "+ clientes[indice][1]);
            System.out.println();
        }
    }
}
