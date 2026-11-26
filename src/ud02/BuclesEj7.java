package ud02;

import java.util.Scanner;

public class BuclesEj7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inferior, superior, num, igual= 0, fuera = 0, suma = 0;

        do {
            System.out.println("Introduzca el límite inferior de un intervalo: ");
            inferior = sc.nextInt();
            System.out.println("Introduzca el límite superior de un intervalo: ");
            superior = sc.nextInt();
        } while (inferior > superior);  

        do {
            System.out.println("Introduzca números: ");
            num = sc.nextInt();
            if (num >= inferior && num <= superior) {
                suma = suma + num;
            } else {
                fuera++;
            }
            if (num == inferior || num == superior) {
                igual++;
            }
        } while (num != 0);
        
        System.out.println("La suma de los números dentro del intervalo es " + suma);
        System.out.println(fuera +" números estaban fuera del intervalo");
        System.out.println(igual + " números eran iguales a los límites del intervalo");

        sc.close();
        }
    }
