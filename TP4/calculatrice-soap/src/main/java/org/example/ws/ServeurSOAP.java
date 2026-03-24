package org.example.ws;

import javax.xml.ws.Endpoint;

public class ServeurSOAP {
    public static void main(String[] args) {
        // L'adresse où le service sera accessible
        String url = "http://localhost:9000/calculatrice";
        
        System.out.println("Démarrage du serveur...");
        
        // On publie le service : on lie l'URL à une instance de notre calculatrice
        Endpoint.publish(url, new CalculatriceImp());
        
        System.out.println("Service SOAP démarré avec succès !");
        System.out.println("Lien vers le contrat (WSDL) : " + url + "?wsdl");
    }
}
