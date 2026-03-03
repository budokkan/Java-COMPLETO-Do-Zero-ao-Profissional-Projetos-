package fundamentos;

public class NotaçõesPonto {

	
	public static void main(String[] args) {
		
		String s = "Bom Dia X ";
		s = s.toUpperCase();
		    //Esse comando não muda o valor mais seu formato, pode ver que vai torna todo maisculo 
		
	    s= s.replace("X", "Senhora");
	       //nesse comando o valor "X" será substituido pelo "SENHORA" 
	    s = s.concat("!!!");
	       //nesse caso o valor sera jogado pro final da frase 
	    
		System.out.println(s);
		
		String y = "Bom Dia X"
				.concat("!!!")
				.replace("X", "Z")
				.toUpperCase();
		
		System.out.println(y);
		
	}
}
