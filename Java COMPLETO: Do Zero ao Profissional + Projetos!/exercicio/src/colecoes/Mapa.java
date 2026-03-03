package colecoes;

import java.util.Map.Entry;
import java.util.HashMap;
import java.util.Map;

public class Mapa {

	public static void main(String[] args) {
		
		Map<Integer, String> usuarios = new HashMap<Integer, String>();
	
		usuarios.put(1, "roberto");
		usuarios.put(2, "PEDRO");
		usuarios.put(3, "joao");
		usuarios.put(4, "claudio ");
		
		System.out.println(usuarios.size()); //size mostra a chave do put
		System.out.println(usuarios.isEmpty()); //isEmpty mostra o valores
	
	    System.out.println(usuarios.keySet()); // keuset mostra todas as chaves
	    System.out.println(usuarios.values()); // mostra todos os valores
	    System.out.println(usuarios.entrySet()); //pega todas chaves e valores 
	
	    System.out.println(usuarios.containsKey(1)); //confere se tem a chave
	    System.out.println(usuarios.containsValue("roberto")); //confere se tem valor   
	
	    System.out.println(usuarios.get(1)); //get mostra o valor da chave escolhida
	    System.out.println(usuarios.remove(2)); // isso remove um chave e valor 
	    
	    for(int chave: usuarios.keySet()) {
	    	System.out.println(chave);
	    }
	    for(String valor: usuarios.values()) {
	    	System.out.println(valor);
	    }
	    for(Entry<Integer, String> registro: usuarios.entrySet()) {
	    	System.out.print(registro.getKey() + "==> ");
	    	System.out.print(registro.getValue() + "==> ");
	    }
	
	}
}
