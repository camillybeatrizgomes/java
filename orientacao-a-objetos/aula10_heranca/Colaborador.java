package aula10_heranca;

public class Colaborador extends Pessoa {
    // Atributos
    private String cargo;
    private double salario;

    // Construtor
    public Colaborador(String nome, int idade, String cargo, double salario) {
        // Chama o construtor da superclasse (Pessoa)
        this.nome = nome;
        this.idade = idade;
        this.cargo = cargo;
        this.salario = salario;

        // Exibe as informações
        mensagemPessoa(); // Método da superclasse
        mensagemColaborador(); // Método da subclasse
    }

    // Método
    private void mensagemColaborador() {
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: " + salario);
    }
}
