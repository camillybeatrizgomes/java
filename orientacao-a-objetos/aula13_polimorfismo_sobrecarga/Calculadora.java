package aula13_polimorfismo_sobrecarga;

public class Calculadora {
    // Primeiro método
    public int somar(int n1, int n2){
        return n1 + n2;
    }

    // Segundo método
    public int somar(int n1, int n2, int n3){
        return n1 + n2 + n3;
    }

    /*
        Polimorfismo é uma técnica que permite que métodos com o mesmo nome possam ter comportamentos diferentes dependendo do contexto em que são chamados.
        A sobrecarga de métodos é uma forma de polimorfismo que ocorre quando vários métodos em uma classe têm o mesmo nome, mas diferem em seus parâmetros (tipo, número ou ambos).
    */
}
