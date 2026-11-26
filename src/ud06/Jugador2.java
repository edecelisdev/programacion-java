package ud06;

public class Jugador2 {
    private String nombre;
    private int posicion;
    private int goles;
    private String[] posiciones;

    public static final int PORTERO = 0;
    public static final int DEFENSA = 1;
    public static final int CENTROCAMPISTA = 2;
    public static final int DELANTERO = 3;
    
    public Jugador2(String nombre, int posicion, int goles) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.goles = goles;
        posiciones = new String[] {"Portero", "Defensa", "Centrocampista", "Delantero"};
    }

    @Override
    public String toString() {
        return nombre + ": " + posiciones[posicion] + " ha marcado " + goles + " goles";
    }

    public String getNombre() {
        return nombre;
    }

    public int getPosicion() {
        return posicion;
    }
}
