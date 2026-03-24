package org.example;

import com.example.client.CalculatriceImpService;
import com.example.client.ICalculatrice;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Client SOAP lancé ---");

        // 1. On crée une instance du Service (généré par wsimport)
        CalculatriceImpService service = new CalculatriceImpService();

        // 2. On récupère le "Proxy" (le port) qui permet de parler au serveur
        ICalculatrice calculatrice = service.getCalculatriceImpPort();

        // 3. On appelle les méthodes comme si elles étaient locales !
        double a = 50;
        double b = 40;
        
        double resultatAdd = calculatrice.add(a, b);
        System.out.println("Résultat de l'addition (" + a + " + " + b + ") = " + resultatAdd);

        double resultatMult = calculatrice.multiply(10, 5);
        System.out.println("Résultat de la multiplication (10 * 5) = " + resultatMult);
        
        System.out.println("--- Fin de l'appel ---");
    }
}