package ud06;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequePilaEjemplo {
    public static void main(String[] args) {
        Deque<String> pila = new ArrayDeque<>();

        // Agregar elementos a la pila
        pila.push("Elemento 1");
        pila.push("Elemento 2");
        pila.push("Elemento 3");
        System.out.println("Pila después de los push: " + pila);

        // Ver el elemento en la parte superior (peek)
        String cima = pila.peek();
        System.out.println("Elemento en la cima(peek): " + cima);

        // Eliminar elementos (pop)
        String eliminado = pila.pop();
        System.out.println("Elemento eliminado (pop): " + eliminado);
        System.out.println("Pila después del pop: " + pila);

        // Verificar si la pila está vacía
        boolean estaVacia = pila.isEmpty();
        System.out.println("¿La pila está vacía?: " + estaVacia);

        // Agregar más elementos y verificar el tamaño
        pila.push("Elemento 4");
        pila.push("Elemento 5");
        System.out.println("Pila actual: " + pila);
        System.out.println("Tamaño de la pila: " + pila.size());

        // Limpiar la pila
        pila.clear();
        System.out.println("Pila después de clear: " + pila);
    }
}
