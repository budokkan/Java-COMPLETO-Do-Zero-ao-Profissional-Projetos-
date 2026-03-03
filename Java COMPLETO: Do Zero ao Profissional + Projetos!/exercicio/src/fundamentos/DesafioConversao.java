package fundamentos;
import java.util.Scanner;

public class DesafioConversao {
    public static void main(String[] args) {
    	
    	Scanner teclado = new Scanner(System.in);
    	
    	System.out.print("Digite o valor do salario do joão:");
    	String salario1 = teclado.nextLine();
    	
    	System.out.print("Digite o valor do salario de Maria:");
    	String salario2 = teclado.nextLine();
    	
    	System.out.print("Digite o valor do salario de jose:");
    	String salario3 = teclado.nextLine();
	
         
    	double valor1 = Double.parseDouble(salario1.replace(",", "."));
    	double valor2 = Double.parseDouble(salario2.replace(",", "."));
    	double valor3 = Double.parseDouble(salario3.replace(",", "."));

    	
    	double soma = (valor1 + valor2 + valor3) / 3;
    	System.out.print("A media dos salrios é: " + soma);
    }
	
}

