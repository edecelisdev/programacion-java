package ud06;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio3 {

    public static List<Integer> listaUnion (List<Integer> list1, List<Integer> list2) {
        List<Integer> lUnion = new ArrayList<>();
        for (Integer i : list1) {
            if (lUnion.indexOf(i) == -1)
                lUnion.add(i);
        }

        for (Integer i : list2) {
            if (lUnion.indexOf(i) == -1)
                lUnion.add(i);
        }
        return lUnion;
    }

    public static List<Integer> listaInterseccion (List<Integer> list1, List<Integer> list2) {
        List<Integer> lInters = new ArrayList<>();

        for (Integer i : list1) {
            if (list2.indexOf(i) != -1 && lInters.indexOf(i) == -1)
                lInters.add(i);
        }

        return lInters;
    }
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>(List.of(1, 3, 5, 6));
        List<Integer> l2 = new ArrayList<>(List.of(2, 3, 4, 6));

        System.out.println(Ejercicio3.listaUnion(l1, l2));
        System.out.println(Ejercicio3.listaInterseccion(l1, l2));

    }
}
