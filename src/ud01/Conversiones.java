package ud01;

public class Conversiones {
    public static void main(String[] args) {
        int a = 2;
        double b = 3.0;

        // Operadores de multiplicación (*), división (/) y suma (+) separados por
        // también separamos el operador de asignación (=).
        float c = (float) (20000 * a / b + 5);

        // Separamos el operador de concatenación (+) del operador de casting
        System.out.println("Valor en formato float: " + c);
        System.out.println("Valor en formato double: " + (double) c);
        System.out.println("Valor en formato byte: " + (byte) c);
        System.out.println("Valor en formato short: " + (short) c);
        System.out.println("Valor en formato int: " + (int) c);
        System.out.println("Valor en formato long: " + (long) c);
    }
}
