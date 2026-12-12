public class GestionFacture {

    public static void main(String[] args) {

        
        if (args.length != 4) {
            System.out.println("Erreur : 4 arguments attendus.");
            System.out.println("Usage : java GestionFacture <produit> <prix> <quantite> <typeClient>");
        } else {
            
            String nom = normaliserNomProduit(args[0]);
            double prix = Double.parseDouble(args[1]);
            int quantite = Integer.parseInt(args[2]);
            String typeClient = args[3].trim();

            double tauxClient = determinerTauxRemiseClient(typeClient);

        
            if (verifierDonnees(nom, prix, quantite, tauxClient)) {
                afficherFacture(nom, prix, quantite, typeClient);
            }
        }

    }

    
    public static String normaliserNomProduit(String nom) {
        return nom.trim();
    }

    
    public static boolean verifierDonnees(String nom, double prix,
            int quantite, double tauxRemiseClient) {

        if (nom.length() == 0) {
            System.out.println("Erreur : le nom du produit est vide.");
            return false;
        }
        if (prix <= 0) {
            System.out.println("Erreur : le prix unitaire doit etre strictement positif.");
            return false;
        }
        if (quantite <= 0) {
            System.out.println("Erreur : la quantite doit etre strictement positive.");
            return false;
        }
        if (tauxRemiseClient < 0) {
            System.out.println("Erreur : type de client inconnu (Standard, Fidele ou Premium).");
            return false;
        }
        return true;
    }

    public static double calculerMontantInitial(double prix, int quantite) {
        return prix * quantite;
    }

    public static double determinerTauxRemiseCommerciale(double montant) {
        if (montant < 25000) {
            return 0;
        } else if (montant < 50000) {
            return 5;
        } else if (montant < 100000) {
            return 10;
        } else {
            return 15;
        }
    }

    
    public static double determinerTauxRemiseClient(String typeClient) {
        switch (typeClient.trim().toLowerCase()) {
            case "standard":
                return 0;
            case "fidele":
                return 5;
            case "premium":
                return 10;
            default:
                return -1;
        }
    }

    public static double calculerRemise(double montant, double taux) {
        return montant * taux / 100;
    }

    public static void afficherFacture(String nom, double prix,
            int quantite, String typeClient) {

        double montantInitial = calculerMontantInitial(prix, quantite);

        double tauxCommercial = determinerTauxRemiseCommerciale(montantInitial);
        double remiseCommerciale = calculerRemise(montantInitial, tauxCommercial);

        double tauxClient = determinerTauxRemiseClient(typeClient);
        double remiseClient = calculerRemise(montantInitial, tauxClient);

        double totalRemises = remiseCommerciale + remiseClient;
        double montantFinal = montantInitial - totalRemises;

        System.out.println("========== FACTURE ==========");
        System.out.println("Produit               : " + nom);
        System.out.println("Prix unitaire         : " + prix + " FCFA");
        System.out.println("Quantite              : " + quantite);
        System.out.println("Type de client        : " + typeClient);
        System.out.println("Montant initial       : " + montantInitial + " FCFA");
        System.out.println("Remise commerciale    : " + tauxCommercial + " % = " + remiseCommerciale + " FCFA");
        System.out.println("Remise client         : " + tauxClient + " % = " + remiseClient + " FCFA");
        System.out.println("Total des remises     : " + totalRemises + " FCFA");
        System.out.println("MONTANT A PAYER       : " + montantFinal + " FCFA");
        System.out.println("=============================");
    }

}