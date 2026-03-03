package oo;

public class CompraTeste {

	public static void main(String[] args) {
		
		Compra compra1 =  new Compra();
		compra1.cliente = "joao pedro ";
		
		compra1.adicionarItem(new Item("caneta", 20, 7.45));
		compra1.adicionarItem(new Item("borracha", 12, 5.45));
		compra1.adicionarItem(new Item("caderno", 10, 4.45));
		
		System.out.println(compra1.itens.size());
		System.out.println(compra1.obterValorTotal());
	}
}
