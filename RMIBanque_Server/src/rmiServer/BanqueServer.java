package rmiServer;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;
import rmiService.BanqueImpl;
import rmiService.IBanque;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // Option 1 : créer le registre depuis le code (pratique pour tests)
             java.rmi.registry.LocateRegistry.createRegistry(1099);

            // Instancier le service
            IBanque banque = new BanqueImpl();

            // Utilisation de JNDI pour binder l'objet
            // Si jndi.properties est présent dans src, InitialContext prendra la config.
            Context ctx = new InitialContext();
            // nom JNDI choisi :
            String name = "rmi:BanqueService";
            ctx.bind(name, banque);

            System.out.println("Serveur RMI avec JNDI démarré et BanqueService bindé sous : " + name);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
