package ud02;

public class PruebaBucleFor {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            double potencia = Math.pow(i, 2);
            System.out.println("El cuadrado de " + i + " es: " + potencia);
        }
    }
}
