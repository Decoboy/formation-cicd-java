package fr.formation;

public class Main {

    public static void main(String[] args) {

        Calculatrice calculatrice = new Calculatrice();

        int resultat = calculatrice.additionner(10, 20);

        System.out.println("Résultat : " + resultat);
    }
}