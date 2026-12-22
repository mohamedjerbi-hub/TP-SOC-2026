package ma.ensc.client;

import ma.ensc.proxy.BanqueService;
import ma.ensc.proxy.BanqueWS;
import ma.ensc.proxy.Compte;

public class ClientWS {

    public static void main(String[] args) {

        BanqueWS stub = new BanqueService().getBanqueWSPort();

        System.out.println("=== Conversion ===");
        System.out.println("Le montant converti est : " + stub.convert(4500));

        System.out.println("\n=== Compte ID=3 ===");
        Compte c = stub.getCompte(3);
        System.out.println("Code    : " + c.getCode());
        System.out.println("Solde   : " + c.getSolde());

        System.out.println("\n=== Liste des comptes ===");
        for (Compte compte : stub.getComptes()) {
            System.out.println("Code: " + compte.getCode() + " | Solde: " + compte.getSolde());
        }
    }
}
