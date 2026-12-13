public class Siglas {
 public static void main(String[] args) {
         String texto = "Escuela Oficial de Idiomas";
         System.out.println(Siglas(texto));
         }
 public static String Siglas(String texto) {
         String siglas = "";
         String[] cadenas = texto.split("\\s+");
         for (int i = 0; i < cadenas.length; i++) {
             if (Character.isUpperCase(cadenas[i].charAt(0))) {
                 siglas += cadenas[i].charAt(0);
                 }
             }
         return siglas;
 }
 }
