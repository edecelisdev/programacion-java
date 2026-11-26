package ud05.ejercicios_iniciales;

public class Maximo {

    public static int maximoEstatico(int a, int b) {
        return (a > b) ? a : b;
    }

    public int maximoNoEstatico(int a, int b) {
        return (a > b) ? a : b;
    }

    public static void main(String[] args) {
        int num1 = 10, num2 = 20;

        int maxEstatico = maximoEstatico(num1, num2);
        System.out.println("Máximo (método estático): " + maxEstatico);

        Maximo prueba = new Maximo();
        int maxNoEstatico = prueba.maximoNoEstatico(num1, num2);
        System.out.println("Máximo (método no estático): " + maxNoEstatico);
    }
}
