package ud01;

public class CalculoArea {
    public static void main (String[] args) {
        double radio; //Declarar radio
        double area; //Declarar area

        // Asignar un valor al radio.
        radio = 20; //Ahora radio vale 20.

        // Calcular el área
        area = radio * radio * 3.14159;

        //Mostrar los resultados
        System.out.println("El área del radio " + radio + " es " + area);
    }
}
