package classe;

public class Usuario {

    String nome;
    String email;

    @Override
    public boolean equals(Object objeto) {
        // Verifica se o objeto passado é do tipo Usuario
        if (objeto instanceof Usuario) {
            Usuario outro = (Usuario) objeto;

            // Compara os atributos internos
            boolean nomeIgual = outro.nome.equals(this.nome);
            boolean emailIgual = outro.email.equals(this.email);

            return nomeIgual && emailIgual;
        } else {
            return false;
        }
    }
    
    // Em Java, é boa prática sobrescrever o hashCode sempre que sobrescrever o equals
}