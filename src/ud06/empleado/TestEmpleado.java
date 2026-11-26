package ud06.empleado;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestEmpleado {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Manuel", 20, 1500);
        Empleado e2 = new Empleado("Juan", 30, 2000);
        Empleado e3 = new Empleado("Pedro", 18, 2500);
        Empleado e4 = new Empleado("Paco", 40, 3000);

        List<Empleado> lista = new ArrayList<>();
        lista.add(e1);
        lista.add(e2);
        lista.add(e3);
        lista.add(e4);

        Collections.shuffle(lista);
        System.out.println("\n" + lista);

        Collections.sort(lista, new ComparatorEmpleadoEdad());
        System.out.println("\nPor edad: " + lista);

        Collections.sort(lista, new Comparator<Empleado>() {
            @Override
            public int compare(Empleado e1, Empleado e2) {
                return Double.compare(e1.getSalario(), e2.getSalario());
            }
        });
        System.out.println("\nPor salario: " + lista);

        Collections.sort(lista, (x, y) -> x.getNombre().compareToIgnoreCase(y.getNombre()));
        System.out.println("\nPor nombre: " + lista + "\n");
    }
}
