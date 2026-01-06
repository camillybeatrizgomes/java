public class Escolha {

    public static void main(String[] args) {
        // Variável
        String cidade = "São Paulo";

        // Switch Expressions
        String mensagem = switch(cidade) {
            case "São Paulo" -> "Maior cidade do país.";
            case "Rio de Janeiro" -> "Cidade de belas praias.";
            default -> "Cidade não encontrada.";
        };
        System.out.println(mensagem);
    }
}