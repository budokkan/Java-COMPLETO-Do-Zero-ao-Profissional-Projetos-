package arrays;

import java.util.Arrays;

public class Exercicio {

    public static void main(String[] args) {
        
        // 1. Instanciação com tamanho fixo (os valores iniciam como 0.0)
        double[] notasAlunoA = new double[4];
        System.out.println(Arrays.toString(notasAlunoA)); // Exibe: [0.0, 0.0, 0.0, 0.0]
        
        // Atribuição de valores via índice (começa sempre em 0)
        notasAlunoA[0] = 7.9;
        notasAlunoA[1] = 8;
        notasAlunoA[2] = 6.7;
        notasAlunoA[3] = 9.7;
        
        System.out.println(Arrays.toString(notasAlunoA));
        
        // Percorrendo o array para calcular a média
        double totalAlunoA = 0;
        for(int i = 0; i < notasAlunoA.length; i++) {
            totalAlunoA += notasAlunoA[i];
        }
        System.out.println("Média Aluno A: " + (totalAlunoA / notasAlunoA.length));
        
        
        // 2. Instanciação direta (Valores definidos na criação)
        double[] notasAlunoB = {6.8, 9.0, 6.0, 10};
        
        double totalAlunoB = 0;
        for (int i = 0; i < notasAlunoB.length; i++) {
            totalAlunoB += notasAlunoB[i];
        }
        System.out.println("Média Aluno B: " + (totalAlunoB / notasAlunoB.length));
    }
}