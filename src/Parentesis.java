public class Parentesis {

    public static void main(String[] args) {
        String texto = "Esto (es (un ejemplo) (de) una (cadena bien) parentizada)";
        System.out.println(esParentizada(texto));
    }

    public static boolean esParentizada(String texto) {
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == '(') {
                contador++;
            } else if (texto.charAt(i) == ')') {
                contador--;
            }

            if (contador < 0) {
                return false;
            }
        }

        return contador == 0;
    }
}