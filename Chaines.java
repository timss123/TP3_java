public class Chaines {

    public static void main(String[] args) {
        String typeClient1 = "Premium";
String typeClient2 = "premium";

System.out.println("equals : " + typeClient1.equals(typeClient2));
System.out.println("equalsIgnoreCase : " + typeClient1.equalsIgnoreCase(typeClient2));

        String texte = args[0];

        System.out.println(texte);
        System.out.println(texte.length());
        System.out.println(texte.toUpperCase());

        // Ajouts demandés
        String nettoye = texte.trim();
        System.out.println("Texte nettoye : [" + nettoye + "]");
        System.out.println("Longueur : " + nettoye.length());
        System.out.println("Minuscules : " + nettoye.toLowerCase());
        System.out.println("Premier caractere : " + nettoye.charAt(0));
        System.out.println("Dernier caractere : " + nettoye.charAt(nettoye.length() - 1));
        System.out.println("4 premiers caracteres : " + nettoye.substring(0, 4));
        System.out.println("Contient Java : " + nettoye.contains("Java"));
    }

}