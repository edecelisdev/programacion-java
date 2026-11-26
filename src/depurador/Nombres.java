package depurador;

public class Nombres {

    public static void main(String[] args) {
        // Cadenas de ejemplo
        String nombre1 = "Ana";
        String nombre2 = "Luis";
        String nombre3 = "Carlos";

        for (int i = 0; i <= 3; i++) { 
            char letra1 = nombre1.charAt(i);
            char letra2 = nombre2.charAt(i);
            char letra3 = nombre3.charAt(i);
            System.out.println("Letras en posición " + i + ": " + letra1 + ", " + letra2 + ", " + letra3);
        }
    }
}
