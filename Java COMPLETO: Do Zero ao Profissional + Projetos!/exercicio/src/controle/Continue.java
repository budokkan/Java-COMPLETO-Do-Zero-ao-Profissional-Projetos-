package controle;

public class Continue {

    public static void main(String[] args) {
        
        // Exemplo: Imprimir apenas números ímpares
        for (int i = 0; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // Se o número for par, pula para a próxima iteração
            }
            System.out.println("Número ímpar: " + i);
        }

        System.out.println("---");

        // Exemplo 2: Pular um número específico
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue; 
            }
            System.out.println("Contando... " + i);
        }
    }
}