package aula13_polimorfismo_sobrecarga;

public class Main {
    public static void main(String[] args) {
        Calculadora c =new Calculadora();
        System.out.println(c.somar(2, 3));
        System.out.println(c.somar(6, 3, 5));
    }
}
