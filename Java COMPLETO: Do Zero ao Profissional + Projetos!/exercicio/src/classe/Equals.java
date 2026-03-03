package classe;

import java.util.Date;

public class Equals {

    public static void main(String[] args) {

        Usuario u1 = new Usuario();
        u1.nome = "pedro silva";
        u1.email = "pedro.silva@gmail.com.br";

        Usuario u2 = new Usuario();
        u2.nome = "pedro silva";
        u2.email = "pedro.silva@gmail.com.br";

        // 1. False: São objetos diferentes na memória (endereços diferentes)
        System.out.println(u1 == u2); 
        
        // 2. True: Agora o método que você criou compara o CONTEÚDO
        System.out.println(u1.equals(u2)); 
        
        // 3. True: Um objeto é sempre igual a ele mesmo
        System.out.println(u1.equals(u1)); 

        // 4. False: O 'instanceof' detecta que Date não é Usuario
        System.out.println(u2.equals(new Date()));
    }
}