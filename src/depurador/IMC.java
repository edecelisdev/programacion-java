package depurador;

public class IMC {
    public static void main(String[] args) {
        // Paciente 1
        double peso1 = 70;
        double altura1 = 1.8;
        double imc1 = peso1 / altura1; 
        System.out.printf("El IMC del paciente 1 es: %.2f%n", imc1);

        // Paciente 2
        double peso2 = 80;
        double altura2 = 1.9;
        double imc2 = peso1 / (altura2 * altura2); 
        System.out.printf("El IMC del paciente 2 es: %.2f%n", imc2);

        // Paciente 3
        double peso3 = 150;
        double altura3 = 1.7;
        double imc3 = peso3 / (altura3 * altura3);
        System.out.printf("El IMC del paciente 3 es: %.2f%n", imc3);
    }
}

