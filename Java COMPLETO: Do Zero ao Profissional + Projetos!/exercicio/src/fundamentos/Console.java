package fundamentos;
import java.util.Scanner;

public class Console {
 
   public static void main(String[] args) {
	   
	   System.out.print("bom dia");
	   System.out.print("dia\n\n");
	   
	   System.out.println("bom dia");
	   System.out.println("dia");
	   
	   System.out.printf("Megasena: %d %d %d %d %d %d %n",
			   1, 2, 3, 4, 5, 6);
	   System.out.printf("salario: %.1f%n", 1234.5678);
	   
	   Scanner entrada = new Scanner(System.in);
	   
	   System.out.print("digite o seu nome");
	   String nome = entrada.nextLine();
	   
	   System.out.print("Digite o seu sobrenome: ");
	   String sobrenome = entrada.nextLine();
	   
	   System.out.print("Digite o sua idade: ");
	   int idade = entrada.nextInt();
	   
	   System.out.printf("%s %s %d anos.%n", nome, sobrenome, idade);
	   
	   entrada.close();
   }
}
