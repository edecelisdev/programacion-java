package ud04.arrays;

import java.util.Scanner;

public class VectorEmpleados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empleado[] vectorEmpleados = new Empleado[4];

        for (int i = 0; i < 4; i++) {
            String cadena = sc.nextLine();

            String[] partido = cadena.split(";");
            String nombre = partido[0];
            double salario = Double.parseDouble(partido[1]);
            int edad = Integer.parseInt(partido[2]);

            vectorEmpleados[i] = new Empleado(nombre, salario, edad);
        }

        System.out.println("Empleados con salarios mayores a 50000 euros: ");
        for (Empleado x : vectorEmpleados) {
            if (x.getSalario() > 50000) {
                System.out.println(x.toString());
            }
        }
        sc.close();
    }
}
