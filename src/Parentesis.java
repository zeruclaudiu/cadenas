public class Parentesis {
    public static void main(String[] args) {
        String palabras = "una ()cadena (mal (parentizada)";
        int contador=0;
        for(int i = 0; i< palabras.length(); i++){
            if (palabras.charAt(i)=='('){
                contador++;

            }else if (palabras.charAt(i)==')'){
                contador--;

            }

        }
        if(contador!=0){
            System.out.println("esta mal");

        }
        else {
            System.out.println("esta bien");
        }
    }
}
