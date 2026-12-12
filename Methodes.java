public class Methodes {

   public static void main(String[] args) {

    double montant = calculerMontant(1500, 4);
    double remise = calculerRemise(montant, 10);
    afficherResultat(montant, remise);

    double montant2 = calculerMontant(25000, 3);
    double remise2 = calculerRemise(montant2, 5);
    afficherResultat(montant2, remise2);

}

    public static double calculerMontant(double prix, int quantite) {

        return prix * quantite;

    }
    public static double calculerRemise(double montant, double taux) {

    return montant * taux / 100;

}
public static void afficherResultat(double montantInitial, double montantRemise) {

    double montantFinal = montantInitial - montantRemise;

    System.out.println("Montant initial : " + montantInitial + " FCFA");
    System.out.println("Montant de la remise : " + montantRemise + " FCFA");
    System.out.println("Montant a payer : " + montantFinal + " FCFA");


}


}
