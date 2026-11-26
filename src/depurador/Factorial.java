package depurador;

public class Factorial {

    public static void main(String[] args) {
        int n1 = 5;
        int factorial1 = 1;
        for (int i = 1; i <= n1; i++) {
            factorial1 *= i; 
        }
        System.out.println("Factorial de " + n1 + " es: " + factorial1);

        int n2 = 20;
        long factorial2 = 1;
        for (int i = 1; i <= n2; i++) {
            factorial2 *= i; 
        }
        System.out.println("Factorial de " + n2 + " es: " + factorial2);

        int n3 = -3;
        int factorial3 = 1;
        for (int i = 1; i <= n3; i++) { 
            factorial3 *= i;
        }
        System.out.println("Factorial de " + n3 + " es: " + factorial3);
    }
}
