package ud05.empresa;

public class TestEmpleado {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Juan", "12345678A", 2010, 18000);
        Empleado e2 = new Empleado("Carlos", "87654321B", 2000, 40000);

        System.out.println(e1);
        System.out.println(e2);

        Empleado menor;
        menor = e1.getSueldoBrutoAnual() < e2.getSueldoBrutoAnual() ? e1 : e2;
        menor.incrementarSueldo(20);;

        Empleado masAntiguo;
        masAntiguo = e1.antiguedad() > e2.antiguedad() ? e1 : e2;
        masAntiguo.incrementarSueldo(10);

        Empleado.calcularIRPF(e1.getSueldoBrutoAnual() / 12);
        Empleado.calcularIRPF(e2.getSueldoBrutoAnual() / 12);

        System.out.println(e1);
        System.out.println(e2);
    }
}
