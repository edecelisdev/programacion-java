package ud06;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio4 {
    public static List<Integer> listaUnion (List<Integer> list1, List<Integer> list2) {
        List<Integer> lUnion = new ArrayList<>();
            lUnion.addAll(list1);
            lUnion.addAll(list2);
        return lUnion;
    }

    public static List<Integer> listaInterseccion (List<Integer> list1, List<Integer> list2) {
        list1.retainAll(list2);
        return list1;
    }
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>(List.of(1, 3, 5, 6));
        List<Integer> l2 = new ArrayList<>(List.of(2, 3, 4, 6));

        System.out.println(Ejercicio4.listaUnion(l1, l2));
        System.out.println(Ejercicio4.listaInterseccion(l1, l2));

    }
}
