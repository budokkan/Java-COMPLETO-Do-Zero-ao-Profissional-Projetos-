package controle;

import java.util.Scanner;

public class Dowhile {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		String texto ="por favor";
		
		do {
			System.out.println("voce precisa falar "
					+ "as palavras maigcas");
			System.out.println("quer sair?");
			texto = entrada.nextLine();
		}while(false);
		
		System.out.println("obrigado");
	}
}
