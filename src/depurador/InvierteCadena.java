package depurador;

public class InvierteCadena {
    public static void main(String[] args) {
        String cadena = "Duke";
        String cadenaOriginal = cadena;
        String cadenaNueva = "";

        for (int i = 0; i < cadenaOriginal.length(); i++) {
            char c = cadenaOriginal.charAt(i);
            cadenaNueva = c + cadenaNueva; 
        }

        System.out.println(cadenaNueva);
    }
}
