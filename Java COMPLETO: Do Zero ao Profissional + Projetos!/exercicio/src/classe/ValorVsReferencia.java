package classe;

public class ValorVsReferencia {

    public static void main(String[] args) {
        
        // Atribuição por VALOR (Tipos Primitivos)
        double a = 2;
        double b = a; // b recebe uma CÓPIA do valor de a
        
        a++;
        b--;
        
        System.out.println(a + " " + b); // Saída: 3.0 1.0 (são independentes)

        // Atribuição por REFERÊNCIA (Objetos)
        Data d1 = new Data(1, 1, 2022);
        Data d2 = d1; // d2 aponta para o MESMO ENDEREÇO de memória que d1
        
        d1.dia = 31;
        d2.mes = 12;
        
        // Ambos mostram a mesma data, pois alteram o mesmo objeto na memória
        System.out.println(d1.obterDataFormatada()); // Saída: 31/12/2022
        System.out.println(d2.obterDataFormatada()); // Saída: 31/12/2022
        
        // Método que altera por referência
        voltarDataParaValorPadrao(d1);
        
        System.out.println(d1.obterDataFormatada()); // Saída: 01/01/1970
        System.out.println(d2.obterDataFormatada()); // Saída: 01/01/1970
    }
    
    static void voltarDataParaValorPadrao(Data d) {
        d.dia = 1;
        d.mes = 1;
        d.ano = 1970;
    }
}