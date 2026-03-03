package controle;

public class SwitchSemBreak {

	public static void main(String[] args) {
		
		String faixa = "preta";
		
		switch (faixa.toLowerCase()) {
		case "preta":
			System.out.println("sei o Bassai-Dai..");
		case "marrom":
			System.out.println("sei o tekki shadon");
		case "roxo":
			System.out.println("sei o heian godan");
		case "verde":
			System.out.println("sei o heian yodan");
		case "laranja":
			System.out.println("sei o heian sandan");
		case "vermelho":
			System.out.println("sei o heian nidan");
		case "amarelo":
			System.out.println("sei o heian shodan");
			break;
			default:
			System.out.println("nãi sei nada");
		}
	   System.out.println("Fim");
	   
	   int idade = 2;
	   
	   switch (idade) {
	   case 3:
		   System.out.println("sabe progamar");
	   case 2:
		   System.out.println("saber falar");
	   case 1:
		   System.out.println("sabe andar");
	   case 0:
		   System.out.println("saber respirar");
	   }	   
	}
}
