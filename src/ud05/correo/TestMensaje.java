package ud05.correo;

public class TestMensaje {
    public static void main(String[] args) {
        Mensaje m1 = new Mensaje("Carlos", "María", "Asunto 1", "Texto 1");
        Mensaje m2 = new Mensaje("Manuel", "Ronaldo", "Asunto 2", "Texto 2");
        Mensaje m3 = new Mensaje("Federico", "Diego", "Asunto 3", "Texto 3");

        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);

        System.out.println();
        System.out.println(Mensaje.validar("tuCorreo@gmail.com"));
        System.out.println(Mensaje.validar("tuCorreogmail.com"));
        System.out.println(Mensaje.validar("tuCorreo@gmail"));
        System.out.println(Mensaje.validar("tuCorreo.com@gmail"));
    }
}
