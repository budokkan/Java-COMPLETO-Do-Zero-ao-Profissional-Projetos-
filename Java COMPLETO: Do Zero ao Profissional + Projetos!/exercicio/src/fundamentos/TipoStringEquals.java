package fundamentos;

import java.util.Scanner;

public class TipoStringEquals {
 
	public static void main(String[] args) {
		System.out.println("2" == "2");
		
	  String s1 = new String("2");
	  System.out.println("2" == s1);
	  System.out.println("2".equals(s1));
	  
	  Scanner entrada = new Scanner(System.in);
	  
	  System.out.print("Digite o número 2: ");
      String s2 = entrada.next(); // O Scanner sempre cria um novo objeto
      
      System.out.println("Resultado com == : " + ("2" == s2.trim())); // False
      System.out.println("Resultado com .equals : " + ("2".equals(s2.trim()))); // True
	}
}
