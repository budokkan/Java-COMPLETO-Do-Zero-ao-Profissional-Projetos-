package fundamentos.Operadores;

public class DesafioAritmeticos {

    public static void main(String[] args) {
         
       
        double direitaInterno = ((1 - 5.0) * (2 - 7.0)) / 2;
        double direitaFinal = Math.pow(direitaInterno, 2);
        
        double esquerdaNumerador = Math.pow(6 * (3 + 2), 2);
        double esquerdaDenominador = 3.0 * 2;
        double esquerdaFinal = esquerdaNumerador / esquerdaDenominador;
        
        double subtracao = esquerdaFinal - direitaFinal;
        
        double numeradorFinal = Math.pow(subtracao, 3);
        double denominadorFinal = Math.pow(10, 3);
        
        double resultadoFinal = numeradorFinal / denominadorFinal;
        
        System.out.println("O resultado é: " + resultadoFinal);
    }
}