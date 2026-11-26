package ud06;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class ManejarCola {
    public static void manejarCola(Queue<Integer> queue) {
        
        // Encolar
        queue.offer(1);
        queue.offer(3);
        queue.offer(2);
        queue.offer(5);
        queue.offer(4);
        System.out.println("Cola después de enqueue: " + queue);

        // Acceder al primer elemento (peek)
        int peek = queue.peek();
        System.out.println("Elemento al frente (peek): " + peek);

        // Dequeue (eliminar un elemento)
        int poll = queue.poll();
        System.out.println("Elemento eliminado (poll): " + poll);
        System.out.println("Cola después de dequeue: " + queue);

        // Obtener tamaño de la cola
        int size = queue.size();
        System.out.println("tamaño de la cola: " + size);

        // Verificar si la cola está vacía
        boolean isEmpty = queue.isEmpty();
        System.out.println("¿La cola está vacía?: " + isEmpty);

    }

    public static void main(String[] args) {
        // Implementación con LinkedList
        System.out.println("---- Implementación con LinkedList ----");
        Queue<Integer> queueLinkedList = new LinkedList<>();
        manejarCola(queueLinkedList);

        // Implementación con ArrayDeque
        System.out.println("---- Implementación con ArrayDeque ----");
        Queue<Integer> queueArrayDeque = new ArrayDeque<>();
        manejarCola(queueArrayDeque); 
    }
}
