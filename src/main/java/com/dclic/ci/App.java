package com.dclic.ci;

public class App {
    public static void main(String[] args) {
        Calculatrice c = new Calculatrice();
        System.out.println("2 + 3 = " + c.additionner(2, 3));
        System.out.println("Prix TTC de 1000 F (TVA 18 %) = " + c.prixTTC(1000, 18) + " F");
    }
}
