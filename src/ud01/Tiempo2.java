package ud01;

public class Tiempo2 {
    public static void main(String[] args) {
        int segundos = 367; // Valor de segundos

        int minutos = segundos / 60; // Minutos completos
        int segundosRestantes = segundos % 60; // Segundos sobrantes

        System.out.println(segundos + " segundos son " + minutos + " minutos y " + segundosRestantes + " segundos");
    }
}
