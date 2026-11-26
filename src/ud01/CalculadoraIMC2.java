package ud01;

// Este es el programa principal para calcular el IMC
public class CalculadoraIMC2 {

    // Este es el punto de entrada del programa
    public static void main (String[] args) {

        // Declarar variables para la altura, peso e IMC
        double altura; // altura (en pulgadas)
        double peso; // peso (en libras)
        double imc; // resultado del IMC

        // --- Primer cálculo del IMC ---
        // Asignar valores iniciales
        altura = 70; // 70 pulgadas
        peso = 195; // 195 libras

        // Calcular el IMC con los valores iniciales
        imc = peso / (altura * altura) * 703;
     
        // Mostrar el resultado del IMC anterior.
        System.out.println("IMC anterior: ");
        System.out.println(imc);

        // --- Segundo cálculo del IMC ---
        // Reasignar el valor del peso para el nuevo cálculo
        peso=180; // Nuevo peso en libras

        //Recalcular el IMC con el nuevo peso
        imc= peso / (altura * altura) * 703;
        
        // Mostrar el resultado del IMC actual en pantalla
        System.out.println("IMC actual ");
        System.out.println(imc);
    }
}
