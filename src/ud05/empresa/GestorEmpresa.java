package ud05.empresa;

public class GestorEmpresa {
    public static void main(String[] args) {
        Empresa acme = new Empresa("ACME");
        Empleado e1 = new Empleado("Juan", "12345678A", 2000, 18000);
        Empleado e2 = new Empleado("Carlos", "87654321B", 2023, 40000);


        acme.contratar(e1);
        acme.contratar(e2);
        System.out.println(acme);

        acme.subirTrienio(10);
        System.out.println(acme);

        acme.despedir(e1);
        System.out.println(acme);

    }
}
