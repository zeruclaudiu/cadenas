
public class Alfabetica {

    public static void main(String[] args) {
        String palabra = "amor";

        if (esAlfabetica(palabra)) {
            System.out.println(palabra + " -> Si");
        } else {
            System.out.println(palabra + " -> No");
        }
    }

    public static boolean esAlfabetica(String palabra) {
        for (int i = 0; i < palabra.length() - 1; i++) {
            if (palabra.charAt(i) > palabra.charAt(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
