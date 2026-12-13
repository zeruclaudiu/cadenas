public class SumarBinario {

    public static void main(String[] args) {
        String binario1 = "1010";
        String binario2 = "1111";

        System.out.println(sumaBinario(binario1, binario2));
    }

    public static String sumaBinario(String binario1, String binario2) {
        String resultado = "";
        int acarreo = 0;
        int a, b;

        for (int i = binario1.length() - 1; i >= 0; i--) {
            a = Character.getNumericValue(binario1.charAt(i));
            b = Character.getNumericValue(binario2.charAt(i));

            int suma = a + b + acarreo;

            if (suma == 0) {
                acarreo = 0;
                resultado = "0" + resultado;
            } else if (suma == 1) {
                acarreo = 0;
                resultado = "1" + resultado;
            } else if (suma == 2) {
                acarreo = 1;
                resultado = "0" + resultado;
            } else if (suma == 3) {
                acarreo = 1;
                resultado = "1" + resultado;
            }
        }

        if (acarreo == 1) {
            resultado = "1" + resultado;
        }

        return resultado;
    }
}