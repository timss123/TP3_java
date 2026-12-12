public class TestProduit {

    public static void main(String[] args) {

        Produit cahier = new Produit("Cahier", 1500, 4);
        Produit stylo = new Produit("Stylo", 500, 10);

        System.out.println("Nom : " + cahier.getNom());
        System.out.println("Prix unitaire : " + cahier.getPrixUnitaire());
        System.out.println("Quantite : " + cahier.getQuantite());
        System.out.println("Montant : " + cahier.calculerMontant());
        System.out.println();

        System.out.println("Nom : " + stylo.getNom());
        System.out.println("Prix unitaire : " + stylo.getPrixUnitaire());
        System.out.println("Quantite : " + stylo.getQuantite());
        System.out.println("Montant : " + stylo.calculerMontant());

    }

}