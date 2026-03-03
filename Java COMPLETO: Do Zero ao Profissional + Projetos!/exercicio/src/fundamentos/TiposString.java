package fundamentos;

public class TiposString {
     public static void main(String[] args) {
		System.out.println("Olá pessoal".charAt(2));
		
		String s = "Boa tarde";
		System.out.println(s.concat("!!!")); //concat faz com que os "!!!" fica no final da string variavel s 
		System.out.println(s + "!!!"); // o mesmo do de cima mais com utilizando o operador +
		System.out.println(s.startsWith("boa")); // esse pergunta se a variavel s começa com "boa" resultado em false ja que incia com maiscula o B
		System.out.println(s.toLowerCase().startsWith("boa")); // toLowerCase (tranforma tudo em minusculo) depois verifica se começa com "boa".
		System.out.println(s.toUpperCase().endsWith("TARDE")); //primiero ele tranformara tudo pra maiusculo  e depois faz a verificação que sera true
		System.out.println(s.length()); // esse metodo conta quantas caracteres tem na frase.Atenção o empaço em branco tambem: 9 (B-o-a- -t-a-r-d-e).
		System.out.println(s.toLowerCase().equals("boa tarde")); //O que faz: Transforma o original em minúsculo ("boa tarde") e compara se é exatamente igual a "boa tarde".
		System.out.println(s.equalsIgnoreCase("boa tarde")); //Compara se o conteúdo é igual, ignorando se as letras são maiúsculas ou minúsculas. É o jeito mais elegante de fazer o que você fez na linha anterior.
		
		var nome = "Pedro";
		var sobrenome = "Santos";
		var idade = 33;
		var salario = 12345.987;
		
		System.out.println("nome" + nome + "\nSobrenome: "
				+ sobrenome + "\nIdade:" + idade + "\nSalario: " + salario + "\n\n");
		
		System.out.printf("Nome: %s %s tem %d e ganha %f.", nome, sobrenome, idade, salario);
        
		String frase = String.format("Nome: %s %s tem %d e ganha %f.", nome, sobrenome, idade, salario);
		  System.out.println(frase);
     }
     
}









