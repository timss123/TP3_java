public class Boucles {


    public static void main(String[] args) {
        System.out.println("Boucle do-while :");
int compteurDoWhile = 1;

do {
    System.out.println(compteurDoWhile);
    compteurDoWhile++;
} while (compteurDoWhile <= 5);
        System.out.println("Compte a rebours avec while :");
int compteur = 10;

while (compteur >= 1) {
    System.out.println(compteur);
    compteur--;
}

        // 3.1 : nombres de 1 a 10
        System.out.println("Nombres de 1 a 10 :");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // 3.1 : nombres pairs de 2 a 20
        System.out.println("Nombres pairs de 2 a 20 :");
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }
if (args.length < 1) {
    System.out.println("Usage : java Boucles <nombre entier positif>");
} else {
    int n = Integer.parseInt(args[0]);
    int somme = 0;

    for (int i = 1; i <= n; i++) {
        somme = somme + i;
    }

    System.out.println("Somme de 1 a " + n + " = " + somme);
}

    }

}