package colecoes;

import java.util.HashSet;

public class ConjuntoBaguncado {

    public static void main(String[] args) {
        
        // Criando um conjunto heterogêneo (aviso: gera "warning" por não usar Generics)
        HashSet conjunto = new HashSet();
        
        conjunto.add(1.2); // Corrigido de (1,2) para 1.2 (Double)
        conjunto.add(true);
        conjunto.add("Teste");
        conjunto.add(1);
        conjunto.add('x');
        
        // O tamanho será 5
        System.out.println("Tamanho é: " + conjunto.size());
        
        conjunto.add("Teste"); // Duplicado! Não será adicionado.
        conjunto.add('X');     // Diferente de 'x', será adicionado.
        
        // O tamanho agora será 6
        System.out.println("Tamanho é: " + conjunto.size());
        
        // Remoção
        System.out.println(conjunto.remove("teste")); // false (t minúsculo)
        System.out.println(conjunto.remove("Teste")); // true (encontrou e removeu)
        
        System.out.println("Tamanho final: " + conjunto.size()); // 5
   
       System.out.println();
    
    
    
    
    }
}