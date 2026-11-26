package retos;

import java.util.Scanner;

public class SamLoyd {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNext()) {
            int[] config = new int[16];
            
            // Leer la configuración
            for (int i = 0; i < 16; i++) {
                config[i] = sc.nextInt();
            }
            
            // Contar inversiones
            int inversiones = contarInversiones(config);
            
            // Verificar paridad
            if (inversiones % 2 == 0) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
        
        sc.close();
    }
    
    private static int contarInversiones(int[] config) {
        int inversiones = 0;
        
        // Comparar cada pareja de elementos
        for (int i = 0; i < 16; i++) {
            for (int j = i + 1; j < 16; j++) {
                // Si un número mayor aparece antes que uno menor, es una inversión
                if (config[i] > config[j]) {
                    inversiones++;
                }
            }
        }
        
        return inversiones;
    }
}
