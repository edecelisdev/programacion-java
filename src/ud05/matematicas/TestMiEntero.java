package ud05.matematicas;

public class TestMiEntero {
    public static void main(String[] args) {
        MiEntero m1 = new MiEntero(3);

        System.out.println("Métodos miembro");
        System.out.println(m1.esPar());
        System.out.println(m1.esImpar());
        System.out.println(m1.esPrimo());

        System.out.println("Métodos estáticos (int)");
        System.out.println(MiEntero.esPar(2));
        System.out.println(MiEntero.esImpar(3));
        System.out.println(MiEntero.esPrimo(7));

        System.out.println("Métodos estáticos (MiEntero)");
        MiEntero m2 = new MiEntero(6);
        System.out.println(MiEntero.esPar(m2));
        System.out.println(MiEntero.esImpar(m2));
        System.out.println(MiEntero.esPrimo(m2));

        System.out.println("Método equals");
        System.out.println(m1.equals(3));
        System.out.println(m1.equals(m2));

        System.out.println("Método parseInt");
    }
}
