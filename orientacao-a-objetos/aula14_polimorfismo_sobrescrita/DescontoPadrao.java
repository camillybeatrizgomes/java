package aula14_polimorfismo_sobrescrita;

public class DescontoPadrao {
    // Imposto de Renda
    public double impostoRenda(double salario){
        return salario * 0.10;
    }

    // Vale Transporte
    public double valeTransporte(double salario){
        return salario * 0.06;
    }

    /*
        O polimorfismo de sobrescrita ocorre quando uma subclasse (classe filha) herda um método da superclasse (classe pai) e fornece uma nova implementação para esse método, ou seja, "sobrescreve" o comportamento original do método, sem a necessidade de copiar o código da superclasse para a subclasse. 
        Isso permite que a subclasse adapte o comportamento do método de acordo com suas necessidades específicas, mantendo a estrutura e a assinatura do método original.
    */
}
