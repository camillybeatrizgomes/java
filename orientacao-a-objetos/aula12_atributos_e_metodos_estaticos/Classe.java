package aula12_atributos_e_metodos_estaticos;

public class Classe {
    // Atributo
    public static String nome = "Camilly";

    // Método
    public static void somar(int n1, int n2){
        System.out.println(n1 + n2);
    }

    /*
        Os atributos e métodos estáticos são aqueles que pertencem à classe e não é possível criar objetos para acessá-los. Eles são acessados diretamente pela classe, como mostrado no exemplo da Main.java. Esse comportamento é usado quando queremos compartilhar informações ou funcionalidades que são comuns a todas as instâncias da classe, ou quando não faz sentido criar uma instância para acessar esses membros.
    */
}
