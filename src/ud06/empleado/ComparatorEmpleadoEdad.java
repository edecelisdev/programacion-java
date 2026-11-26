package ud06.empleado;

import java.util.Comparator;

public class ComparatorEmpleadoEdad implements Comparator<Empleado> {

    public int compare(Empleado e1, Empleado e2) {
        return e1.getEdad() - e2.getEdad();
    }
}
