package ud01;

public class EjemploMath {
    public static void main(String[] args) {
        // Valor absoluto
        int negativo = -15;
        int absoluto = Math.abs(negativo);
        System.out.println("abs(-15) = " + absoluto);

        // Máximo y mínimo
        int a = 12;
        int b = 8;
        System.out.println("max(12, 8) = " + Math.max(a, b));
        System.out.println("min(12, 8) = " + Math.min(a, b));

        // Raíz cuadrada
        double raiz = Math.sqrt(81);
        System.out.println("sqrt(81) = " + raiz);

        // Potencia
        double potencia = Math.pow(2, 5); // 2⁵
        System.out.println("pow(2, 5) = " + potencia);

        // Redondeo hacia arriba (ceil)
        double valor1 = 7.3;
        System.out.println("ceil(7.3) = " + Math.ceil(valor1));

        // Redondeo hacia abajo (floor)
        double valor2 = 7.9;
        System.out.println("floor(7.9) = " + Math.floor(valor2));
    }
}
