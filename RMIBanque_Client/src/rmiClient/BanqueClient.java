package rmiClient;

import javax.naming.Context;
import javax.naming.InitialContext;
import metier.Compte;
import rmiService.IBanque;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            Context ctx = new InitialContext(); // utilise jndi.properties du client si présent
            String name = "rmi:BanqueService";
            IBanque banque = (IBanque) ctx.lookup(name);

            // Test : créer deux comptes
            Compte c1 = new Compte(1001, 500.0);
            System.out.println(banque.creerCompte(c1));

            // Récupérer info
            System.out.println(banque.getInfoCompte(1001));

            // Test création même code (devrait renvoyer erreur)
            Compte c2 = new Compte(1001, 200.0);
            System.out.println(banque.creerCompte(c2));

            // Compte introuvable
            System.out.println(banque.getInfoCompte(9999));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
