public class OperadoresLogicos {

    public static void main(String[] args) {
        String formaPagamento = "à vista";
        double valor = 200;

        System.out.println(formaPagamento == "à vista" && valor >= 100);
        System.out.println(formaPagamento == "à prazo" || valor >= 100);
    }
}

// TABELA VERDADE - E (AND)
// VERIFICAÇÃO 01  -  OPERADOR  - VERIFICAÇÃO 02  -  SITUAÇÃO
//     TRUE              E            TRUE             TRUE
//     TRUE              E            FALSE            FALSE
//     FALSE             E            TRUE             FALSE
//     FALSE             E            FALSE            FALSE

// TABELA VERDADE - OU (OR)
// VERIFICAÇÃO 01  -  OPERADOR  - VERIFICAÇÃO 02  -  SITUAÇÃO
//     TRUE              OU           TRUE             TRUE
//     TRUE              OU           FALSE            TRUE
//     FALSE             OU           TRUE             TRUE
//     FALSE             OU           FALSE            FALSE