package aula10_heranca;

public class Pessoa {
    // Atributos
    protected String nome;
    protected int idade;

    // Método
    protected void mensagemPessoa() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }

    /*
        A Herença é o mecanismo pelo qual uma classe (subclasse) pode herdar atributos e métodos de outra classe (superclasse).
        Isso promove a reutilização de código e estabelece uma relação hierárquica entre classes.
        Para que uma classe herde de outra, usamos a palavra-chave 'extends' na declaração da subclasse. 
        Outra coisa importante é o uso do modificador de acesso 'protected', que permite que atributos e métodos sejam acessíveis dentro da própria classe, por subclasses e por classes no mesmo pacote.
    */
}
