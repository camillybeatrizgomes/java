package aula14_polimorfismo_sobrescrita;

public class DescontoDesenvolvedor extends DescontoPadrao {
    // Imposto de Renda
    @Override
    public double impostoRenda(double salario){
        return salario * 0.12;
    }
}
