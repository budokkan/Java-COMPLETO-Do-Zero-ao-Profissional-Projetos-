package controle;

import java.util.Scanner;

public class DesafioWhile {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner (System.in);
		
		int quantidadedenotas = 0;
		double nota = 0;
		double total = 0;
		
		while (nota != -1) {
			System.out.print("Informe a nota (ou -1 para sair): ");
			nota = entrada.nextDouble(); 

			if (nota >= 0 && nota <= 10) {
				total += nota;
				quantidadedenotas++;
			} else if (nota != -1) {
				System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
			}
		}
	
		double media = total / quantidadedenotas;
		System.out.println("media =" + media);
	
	}
}
