package colecoes;

import java.util.ArrayList;

public class Lista {

    public static void main(String[] args) {
        // Boa prática: Use a interface List na declaração
        ArrayList<Usuario> lista = new ArrayList<>();

        lista.add(new Usuario("Ana"));
        lista.add(new Usuario("Carlos"));
        lista.add(new Usuario("Lia"));
        lista.add(new Usuario("Bia"));
        lista.add(new Usuario("Manu"));

        // Acessando pelo índice
        System.out.println("Usuário no índice 3: " + lista.get(3));

        // Removendo por índice (retorna o objeto removido)
        System.out.println("Removendo índice 1: " + lista.remove(1));

        // Removendo por objeto (retorna true/false)
        // Só funciona porque o equals() está implementado!
        boolean removido = lista.remove(new Usuario("Manu"));
        System.out.println("Manu foi removida? " + removido);

        // Verificando existência
        System.out.println("Lia está na lista? " + lista.contains(new Usuario("Lia")));

        System.out.println("\n--- Lista Final ---");
        for (Usuario u : lista) {
            System.out.println(u); // O println chama automaticamente o toString()
        }
    }
}