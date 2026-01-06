package aula14_polimorfismo_sobrescrita;

public class Main {
    public static void main(String[] args) {
        // Criar um objeto
        DescontoPadrao obj = new DescontoDesenvolvedor();
        System.out.println("Imposto de Renda: " + obj.impostoRenda(1000));
        System.out.println("Vale Transporte: " + obj.valeTransporte(1000));

        
    }
}
