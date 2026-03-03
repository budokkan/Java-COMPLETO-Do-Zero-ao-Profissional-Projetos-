package controle;

public class BreakRotulado {

	public static void main(String[] args) {
		
		// "externo" é o rótulo (label) atribuído ao primeiro for
		externo: for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				
				if (i == 1) {
					break externo; // Interrompe o loop rotulado como 'externo'
				}
				
				System.out.printf("[%d %d] ", i, j);
			}
			System.out.println();
		}
		
		System.out.println("\nFim!");
	}
}