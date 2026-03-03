package classe;


public class ProdutoTeste {

	public static void main(String[] args) {
			
		Produto p1 = new Produto();
		p1.nome = "notebook";
		p1.preco = 13123;
		p1.desconto = 20;
		
		var p2 = new Produto();
		p2.nome = "caneta ";
		p2.preco = 1221;
		p2.desconto = 34;
		
		System.out.println(p1.nome);
		System.out.println(p2.nome);
		
		double precofinal1 = p1.precoComDesconto();
		double precofinal2 = p2.precoComDesconto(0.1);
        double mediacarrinho = (precofinal1 + precofinal2 / 2);
		
        System.out.printf("Media do carrinho = R$.2f.", mediacarrinho);
		
	}
}
