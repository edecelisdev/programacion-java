package ud05.empresa;

import java.util.Arrays;

public class Empresa {
    private String nombre;
    private Empleado[] plantilla;
    private int numEmpleados;
    private static final int MAX = 10;

    public Empresa(String nombre) {
        this.nombre = nombre;
        plantilla = new Empleado[MAX];
        numEmpleados = 0;
    }

    public boolean contratar(Empleado e) {
        boolean contratar = true;

        if (numEmpleados < MAX) {
            for (int i = 0; i < numEmpleados; i++) {
                if (plantilla[i].equals(e))
                    contratar = false;
            }
        } else
            contratar = false;

        if (contratar) {
            plantilla[numEmpleados] = e;                
            numEmpleados++;
        }

        return contratar;
    }

    public boolean despedir(Empleado e) {
        boolean despedir = false;

        for (int i = 0; i < numEmpleados; i++) {
            if (plantilla[i].equals(e)) {
                for (int j = i; j < numEmpleados; j++)
                    plantilla[j] = plantilla[j + 1];

                numEmpleados--;
                plantilla[numEmpleados] = null;
                despedir = true;
            }

        }

        return despedir;
    }

    public void subirTrienio(double porcentaje) {
        for (int i = 0; i < numEmpleados; i++) {
            if (plantilla[i].antiguedad() == 3)
                plantilla[i].incrementarSueldo(porcentaje);
        }
    }

    @Override
    public String toString() {
        return "------\nNombre de la empresa: " + nombre + "\nPlantilla:\n" + Arrays.toString(plantilla) + "\nNúmero de empleados: "
                + numEmpleados;
    }

    
}
