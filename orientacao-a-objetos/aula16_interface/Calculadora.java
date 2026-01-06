package aula16_interface;

public class Calculadora implements CalculadoraSimples, CalculadoraCientifica {

    @Override
    public int somar(int numero1, int numero2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'somar'");
    }

    @Override
    public int subtrair(int numero1, int numero2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'subtrair'");
    }

    @Override
    public double seno(int numero) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'seno'");
    }
    
    /*
        Uma interface é um contrato que define um conjunto de métodos que uma classe deve implementar. Ao implementar uma interface, a classe se compromete a fornecer todos os comportamentos definidos na interface. Uma interface é usada para garantir que diferentes classes sigam um padrão comum, ou seja, implementa os mesmos métodos. 
        Para implementar uma interface em Java, a classe deve usar a palavra-chave "implements" seguida do nome da interface. A classe deve então fornecer implementações que correspondam a todos os métodos declarados na interface.
    */
}
