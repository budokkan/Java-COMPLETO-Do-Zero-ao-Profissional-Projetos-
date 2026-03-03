package classe;

public class Produto {

    String nome;
    double preco;
    double desconto;

    // Construtor padrão (sem parâmetros)
    Produto() {
        
    }

    // Construtor personalizado
    Produto(String nomeInicial, double precoInicial, 
            double descontoInicial) {
        nome = nomeInicial;
        preco = precoInicial;
        desconto = descontoInicial;
    }

    // Método para calcular o preço com desconto padrão
    double precoComDesconto() {
        return preco * (1 - desconto);
    }

    // Método para calcular o preço com desconto adicional do gerente
    double precoComDesconto(double descontoDoGerente) {
        return preco * (1 - desconto + descontoDoGerente);
    }
}