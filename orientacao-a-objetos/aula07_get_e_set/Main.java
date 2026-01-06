package aula07_get_e_set;

public class Main {
    public static void main(String[] args) {
        // Criar objeto
        Pessoa p = new Pessoa();
        p.setNome("Camilly");
        System.out.println(p.getNome());
    }

    /*
        Os métodos get e set são usados para acessar e modificar os atributos privados de uma classe.
        Eles fornecem uma maneira controlada de ler e atualizar os valores dos atributos, garantindo encapsulamento e segurança dos dados.
    */
}
