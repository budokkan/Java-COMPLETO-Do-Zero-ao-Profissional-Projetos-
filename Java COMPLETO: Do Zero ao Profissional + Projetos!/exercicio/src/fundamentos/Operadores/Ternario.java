package fundamentos.Operadores;

public class Ternario {

	public static void main(String[] args) {
		
		double media = 7.6;
		String resultado = media >= 7.0? 
				"aprovação" : "em recuperação";
		System.out.println("O aluno esta" + resultado);
	}
}
