package oo.ooDesafio;

public class Sistema {
    
    public static void main(String[] args) {
        

        Compra compra1 = new Compra();
        compra1.adicionarItem("Caneta", 2);
        compra1.adicionarItem("notebook", 10);

        Compra compra2 = new Compra();
        compra2.adicionarItem("Caneta", 2);
        compra2.adicionarItem("notebook", 10);

        Cliente clinte = new Cliente("Maria");


    }
}
