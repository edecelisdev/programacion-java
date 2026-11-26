package ud06;

import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Reto416 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int casos = sc.nextInt();
            if (casos == 0) 
                break;

            Set<String> set = new HashSet<>(casos);
            boolean introducido = true;
            for (int i = 0; i < casos; i++) {
                String fecha = sc.next();
                fecha = fecha.substring(0, fecha.length() - 5);
                introducido = set.add(fecha);

                if (!introducido) {
                    sc.nextLine();
                    break;
                }

            }

            System.out.println(introducido ? "NO" : "SI");
        }
    }
}
