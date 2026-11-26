package retos;

import java.util.Scanner;

public class CuantasMeLlevo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String num1 = sc.next();
            String num2 = sc.next();

            if (num1.equals("0") && num2.equals("0"))
                break;
            
            int acarreo = 0;
            int total = 0;
            
            int i = num1.length() - 1;
            int j = num2.length() - 1;
            
            while (i >= 0 || j >= 0 || acarreo != 0) {
                int d1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
                int d2 = (j >= 0) ? num2.charAt(j) - '0' : 0;
                
                int suma = d1 + d2 + acarreo;
                
                if (suma >= 10) {
                    acarreo = 1;
                    total++;
                } else {
                    acarreo = 0;
                }
                
                i--;
                j--;
            }

            System.out.println(total);
        }
        sc.close();
    }
}