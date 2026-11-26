package ud01;

public class Deportivas {
    public static void main (String[] args){
        double precio = 85.00;
        double rebaja = 0.15 * precio;
        double precioNuevo = 85.00 - rebaja;

        System.out.println("El precio de las zapatillas con la rebaja es de " + precioNuevo);
    }
}
