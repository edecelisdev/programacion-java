package ud01;

// Este es el programa principal para calcular el IMC
public class CalculadoraIMC {

    // Este es el punto de entrada del programa
    public static void main (String[] args) {

        // --- 1. Declaración de variables ---
        // Se crean 3 variables para almacenar números decimales.
        double altura; // altura (en pulgadas)
        double peso; // peso (en libras)
        double imc; // resultado del IMC

        // --- 2. Cálculo del IMC ---
        // Se asignan valores a la altura y el peso.
        altura = 70; // 70 pulgadas
        peso = 195; // 195 libras

        // Se calcula el IMC usando la fórmula para unidades imperiales.
        imc = peso / (altura * altura) * 703;

        // --- 3. Impresión de resultados ---
        // Se muestra un mensaje y el valor del IMC en la consola.
        System.out.println("El IMC actual es: ");
        System.out.println(imc);
    }
}
