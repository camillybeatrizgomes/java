package aula03_metodos;

public class Pessoa {
    // Atributos
    String nome;
    int idade;

    // Método de Apresentação
    void apresentacao() {
        System.out.print("Olá " + nome + " , você tem " + idade + " anos.");
    }

    // Método para retornar a situação
    String situacaoIdade() {
        return idade >= 18 ? "Maior de idade" : "Menor de idade";
    }

    /*
     * Os métodos são blocos de código que executam tarefas específicas. Eles podem receber
     * parâmetros, realizar operações e retornar valores. No exemplo acima, temos dois métodos:
     *  o método 'apresentacao', que exibe uma mensagem com o nome e a idade da pessoa,
     * e o método 'situacaoIdade', que retorna uma string indicando se a pessoa é maior ou menor de idade.
     * 
     * A finalidade dos métodos é organizar o código em partes reutilizáveis e facilitar a manutenção do programa.
     */
}
