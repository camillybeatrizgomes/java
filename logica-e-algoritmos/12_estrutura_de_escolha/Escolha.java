public class Escolha {

    public static void main(String[] args) {
        // Variável
        String cidade = "São Paulo";

        // Estrutura de Escolha
        switch (cidade) {
            case "Recife":
                System.out.println("A melhor cidade do país.");
                break;
            case "Rio de Janeiro":
                System.out.println("Cidade de belas praias.");
            default:
                System.out.println("Cidade não encontrada.");
                break;
        }
    }
}