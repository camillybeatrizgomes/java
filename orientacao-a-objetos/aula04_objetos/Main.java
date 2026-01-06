package aula04_objetos;

public class Main {

    public static void main(String[] args) {
        // Criar objetos da classe Pessoa
        Pessoa p = new Pessoa();
        p.nome = "Camilly";
        p.idade = 22;

        p.apresentacao();

        String situacao = p.situacaoIdade();
        System.out.println("A situação da idade é: " + situacao);

        /*
            Os objetos são instâncias de uma classe, ou seja, trazem as características e comportamentos definidos na classe.

            No exemplo acima, criamos um objeto 'p' da classe 'Pessoa', depois atribuímos valores aos seus atributos 'nome' e 'idade', e chamamos seus métodos 'apresentacao' e 'situacaoIdade' para interagir com o objeto.

            Para executar o código, é necessário iniciar com o método 'main', que é o ponto de entrada do programa em Java.
        */
    }
}
