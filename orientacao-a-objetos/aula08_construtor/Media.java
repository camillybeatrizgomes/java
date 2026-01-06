package aula08_construtor;

public class Media {
    
    // Primeiro construtor
    public Media() {
        System.out.println("Olá, Mundo!");
    }

    // Segundo construtor
    public Media(double n1, double n2) {
        System.out.println("A média é: " + (n1 + n2) / 2);
    }

    /*
        Os contrutores são métodos especiais que são chamados automaticamente quando um objeto é criado.
        Eles têm o mesmo nome da classe e não possuem um tipo de retorno.
        Ele é usado para inicializar os atributos do objeto ou executar qualquer configuração necessária.
    */
}
