package ud06;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Reto624 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int casos = sc.nextInt();

            if (casos == 0)
                break;
            Set<Integer> calcetines = new HashSet<>();

            boolean sinPareja = true;
            int mayor = 0;
            for (int i = 0; i < casos; i++) {
                int calcetin = sc.nextInt();
                sinPareja = calcetines.add(calcetin);

                if (!sinPareja)
                    calcetines.remove((Integer) calcetin);


                mayor = calcetines.size() > mayor ? calcetines.size() : mayor;
            }

            System.out.println(mayor);
        }
    }
}
