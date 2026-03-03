package fundamentos;

public class TiposPrimitivos {
   public static void main(String[] args) {
	   //informações dos funcuionairo
	   
	   
	   //tipos numeros inteiros 
	   byte AnosDeEmpresa= 127; //limite tipo é 128
	   short NumeroDeVoos= 32767;//limite tipo é 32767
	   int id= 56789;
	   long pontosOculumulados = 3_222_222_222L; // o "L" no final diz que esse tipo se tornol long

	   //tipos numeros reias
	   float salario = 11_222.22F;
	   double vendasOcumuladas = 2_991_797_103.01;
	   
	   //tipos numero booleano
	   boolean estaDeFerias = false; // true
	   
	   //tipo caractere
	   char status = 1; //ativo
			   
	   //Dias de Empresa
	     System.out.println(AnosDeEmpresa * 365);
	   
	   //Numeros de Viagem
	   System.out.println(NumeroDeVoos / 2);
	   
	   //pontos por real
	   System.out.println(pontosOculumulados / vendasOcumuladas);
	   
	   System.out.println(id + "ganha" + salario);
	   System.out.println("estar de ferias?" + estaDeFerias );
	   System.out.println("status" + status);
	   
}
}
