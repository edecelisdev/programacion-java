package depurador;

public class DobleLetra {

    public static void main(String[] args) {
        String palabra = "casa";
        char letra = 'a';
        String respuesta = "";

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (c == letra) {
                respuesta = c + "" + c; 
            } else {
                respuesta = respuesta + c;
            }
        }

        System.out.println(respuesta);
    }
}
