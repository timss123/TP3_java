public class AnalyseTexte {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage : java AnalyseTexte <texte>");
        } else {
            String texte = args[0];
            int nbEspaces = 0;

            for (int i = 0; i < texte.length(); i++) {
                System.out.println(texte.charAt(i));

                if (texte.charAt(i) == ' ') {
                    nbEspaces++;
                }
            }

            System.out.println("Nombre d'espaces : " + nbEspaces);
        }

    }

}