package ud05.aparato;

public class TestVentilador {
    public static void main(String[] args) {
        Ventilador v1 = new Ventilador();
        Ventilador v2 = new Ventilador();

        v1.setVelocidad(Ventilador.RAPIDO);
        v1.setRadio(10);
        v1.setColor("amarillo");
        v1.setEncendido(true);

        v2.setVelocidad(Ventilador.MEDIO);

        System.out.println(v1);
        System.out.println(v2);
    }
}
