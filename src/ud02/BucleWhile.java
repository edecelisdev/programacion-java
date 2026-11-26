package ud02;

public class BucleWhile {
    public static void main(String[] args) {
        int n = 5;
        while (n > 0) {
            System.out.println(n); // Se ejectura mientras se cumpla la condición
            n = n - 1; // Se ejectura mientras se cumpla la condición
        }

        System.out.println("¡Despegue!"); // Se ejecuta siempre, fuera del bucle
    }
}
