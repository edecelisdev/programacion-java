package ud05.correo;

public class GestorCorreo {
    public static void main(String[] args) {
        Carpeta c1 = new Carpeta("carpeta");
        Mensaje m1 = new Mensaje("Carlos", "María", "Asunto 1", "Texto 1");
        Mensaje m2 = new Mensaje("Manuel", "Ronaldo", "Asunto 2", "Texto 2");
        Mensaje m3 = new Mensaje("Federico", "Diego", "Asunto 3", "Texto 3");

        c1.aniadir(m1);
        c1.aniadir(m2);
        c1.aniadir(m3);

        System.out.println(c1);
    }
}
