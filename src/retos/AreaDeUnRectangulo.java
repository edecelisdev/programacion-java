package retos;

import java.util.Scanner;

public class AreaDeUnRectangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            if (x2 < x1 || y2 < y1)
                break;

            System.out.println((x2 - x1) * (y2 - y1));
        }
        sc.close();
    }
}
