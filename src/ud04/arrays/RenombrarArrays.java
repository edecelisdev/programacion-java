package ud04.arrays;

public class RenombrarArrays {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 5, 4, 0};
        int index = 1;
        int num = 3;

        // Mover todos los elementos después de index hacia la derecha de una posición
        for (int i = numeros.length - 1; i > index; i--)
            numeros[i] = numeros[i - 1];
        
        // insertar num en el índice correspondiente
        numeros[index] = num;
    }
}
