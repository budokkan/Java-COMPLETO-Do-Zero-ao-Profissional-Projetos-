package arrays;

import java.util.Scanner;

public class Desafio {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("quantas notas: ");
		
		int qtdeNotas = entrada.nextInt();
		
		double[] notas = new double[qtdeNotas];
		
		for (int i = 0; i < notas.length; i++) {
			System.out.print("informe a nota" + (i + 1) + ": ");
			notas[i] = entrada.nextInt();
		}
		
		double total = 0;
		for(double nota: notas) {
			
		}
		double media = total / notas.length;
		System.out.println("A media é " + media + "!");
		entrada.close();
	}
}
