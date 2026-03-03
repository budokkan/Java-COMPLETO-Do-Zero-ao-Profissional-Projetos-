package controle;

public class Break {

    public static void main(String[] args) {
        
        for (int i = 0; i < 10; i++) {
            
            if (i == 5) {
                break; // Interrompe o loop quando i for igual a 5
            }
            
            System.out.println("O valor de i é: " + i);
        }
        
        System.out.println("Fim do programa!");
    }
}