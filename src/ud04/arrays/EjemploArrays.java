package ud04.arrays;
import java.util.Arrays;

public class EjemploArrays {
    public static void main(String[] args) {
        // Ejemplo de fill() - Rellenar un array con un valor específico
        int[] numeros = new int[10];
        Arrays.fill(numeros, 5);
        System.out.println("Array después del fill(): " + Arrays.toString(numeros));

        // Ejemplo de sort() - Ordenar un array
        int[] numerosDesordenados = {9, 3, 5, 2, 8, 6, 1, 7, 10, 4};
        Arrays.sort(numerosDesordenados);
        System.out.println("Array después del sort(): " + Arrays.toString(numerosDesordenados));

        // Ejemplo de equals() - COmparar dos arrays
        int[] array1 = {1, 2, 3, 4};
        int[] array2 = {1, 2, 3, 4};
        int[] array3 = {1, 2, 3, 5};

        System.out.println("¿array1 y array2 son iguales? " + Arrays.equals(array1, array2));
        System.out.println("¿array1 y array3 son iguales? " + Arrays.equals(array1, array3));

        // Ejemplo de binarySearch() - Búsqueda binaria
        int[] numerosOrdenados = {1,2,3,4,5,6,7,8,9,10};
        int indice = Arrays.binarySearch(numerosOrdenados, 5);
        System.out.println("Índice de 5 en el array: " + indice);

        // Ejemplo de copyOfRange() - Copiar un rango de un array
        int[] copia = Arrays.copyOfRange(numerosOrdenados, 2, 7);
        System.out.println("Copia del rango 2-6: " + Arrays.toString(copia));
    }
}
