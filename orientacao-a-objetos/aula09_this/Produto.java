package aula09_this;

public class Produto {
    // Atributo
    private String nome = "Teclado";

    // Construtor
    public Produto(String nome) {
        System.out.println(nome); // Será o valor passado como argumento
        System.out.println(this.nome); // Será o valor do atributo da classe
    }

    /*
        O operador 'this' em Java é uma referência ao próprio objeto atual, ou seja, ao objeto que está sendo manipulado no momento.
        Ele é usado para diferenciar atributos e métodos da classe dos parâmetros do método ou construtor.
        Por exemplo, quando um parâmetro tem o mesmo nome de um atributo, usamos 'this.atributo' para deixar claro que estamos falando do atributo do objeto.
    */
}
