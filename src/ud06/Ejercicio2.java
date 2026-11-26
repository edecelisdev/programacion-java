package ud06;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random rd = new Random();
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        List<Integer> l3 = new ArrayList<>();


        for (int i = 0; i < 100; i++) {
            l1.add((rd.nextInt(1000) + 1));
            l2.add((rd.nextInt(1000) + 1));
        }

        for (int i = 0; i < 100; i++) {
            int n1 = l1.get(i);
            int n2 = l2.get(i);
            l3.add((n1 > n2 ? n1 : n2));
        }

        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
    }
}
