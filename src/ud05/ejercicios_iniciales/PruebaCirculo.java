package ud05.ejercicios_iniciales;

public class PruebaCirculo {
    public static void main(String[] args) {

        // Prueba del tercer constructor (radio + color)
        Circulo c1 = new Circulo(2.0, "azul");
        System.out.println("=== Círculo c1 ===");
        System.out.println("El radio es: " + c1.getRadio());
        System.out.println("El color es: " + c1.getColor());
        System.out.printf("El área es: %.2f%n%n", c1.getArea());

        // Prueba del segundo constructor (solo radio)
        Circulo c2 = new Circulo(2.0);
        System.out.println("=== Círculo c2 ===");
        System.out.println("El radio es: " + c2.getRadio());
        System.out.println("El color es: " + c2.getColor());
        System.out.printf("El área es: %.2f%n%n", c2.getArea());
        System.out.printf("El área es: %.2f%n%n", c2.getArea());

        // Prueba del constructor por defecto
        Circulo c3 = new Circulo();
        System.out.println("=== Círculo c3 ===");
        System.out.println("El radio es: " + c3.getRadio());
        System.out.println("El color es: " + c3.getColor());
        System.out.printf("El área es: %.2f%n%n", c3.getArea());

        // Bonus, uso el constructor de copia y toString()
        Circulo copia = new Circulo(c1);
        System.out.println("=== Círculo copia (de c1) ===");
        System.out.println(copia); // Implícito en println
    }
}
