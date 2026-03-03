package controle;

public class ContinueRotulando {

    public static void main(String[] args) {

        // O rótulo 'externo' aponta para o primeiro for
        externo: for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                
                if (i == 1) {
                    // Pula direto para a próxima iteração do laço 'i'
                    continue externo; 
                }
                
                System.out.printf("[%d %d] ", i, j);
            }
            System.out.println();
        }
        
        System.out.println("\nFim!");
    }
}