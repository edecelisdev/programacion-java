package ud05.hospital;

public class GestorHospital {
    public static void main(String[] args) {
        Hospital h1 = new Hospital();

        Paciente e1 = new Paciente("Paco", 20);
        Paciente e2 = new Paciente("Mario", 32);
        Paciente e3 = new Paciente("Ana", 50);
        Paciente e4 = new Paciente("Julia", 18);
        Paciente e5 = new Paciente("Marta", 64);

        h1.ingresarPaciente(e1);
        h1.ingresarPaciente(e2);
        h1.ingresarPaciente(e3);
        h1.ingresarPaciente(e4);
        h1.ingresarPaciente(e5);

        do {
            System.out.println("-------\n" + h1);
            h1.darAltas();
        } while (h1.primeraLibre() < 3);
    }
}
