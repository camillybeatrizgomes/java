package aula15_abstracao;

public abstract class Crud {
    // Métodos obrigatórios
    public abstract void cadastrar();
    public abstract void selecionar();
    public abstract void alterar();
    public abstract void remover();

    // Métodos opcionais
    public void mensagem(){
        System.out.println("Método opcional...");
    }

    /*
        As classes abstratas são utilizadas quando queremos criar uma classe base que tenha métodos obrigatórios para as classes que a estendem, mas também pode conter métodos opcionais com implementações padrão.
        As classes abstratas não podem ser instanciadas diretamente, ou seja, não podemos criar objetos delas. Elas servem apenas como base para outras classes. Para criar uma classe abstrata, utilizamos a palavra-chave "abstract" na declaração da classe, antes da palavra "class".
    */
}
