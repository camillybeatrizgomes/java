package aula11_super;

public class Pessoa {
    // Atributos
    protected String nome;
    protected int idade;

    // Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método
    protected void mensagemPessoa() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }

    /*
        O comando super() é utilizado para chamar o construtor da superclasse (classe pai) a partir da subclasse (classe filha), ou seja, para inicializar os atributos herdados da superclasse. De uma forma simples, é como se pedissemos ajuda à classe pai para configurar a parte que ela é responsável.
        Por exemplo, na classe Colaborador, que herda de Pessoa, usamos super(nome, idade) dentro do construtor de Colaborador para garantir que os atributos nome e idade sejam corretamente inicializados pela lógica definida no construtor da classe Pessoa.
    */
}
