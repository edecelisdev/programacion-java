package ud06;

public class Jugador implements Comparable<Jugador>{
    private String nombre;
    private int posicion;
    private int goles;
    private String[] posiciones;

    /** Más adelante será un enumerado */

    public static final int PORTERO = 0;
    public static final int DEFENSA = 1;
    public static final int CENTROCAMPISTA = 2;
    public static final int DELANTERO = 3;
    
    public Jugador(String nombre, int posicion, int goles) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.goles = goles;
        posiciones = new String[] {"Portero", "Defensa", "Centrocampista", "Delantero"};
    }

    @Override
    public String toString() {
        return nombre + ": " + posiciones[posicion] + " ha marcado " + goles + " goles";
    }

    public int compareTo(Jugador j) {
        int res = 0;
        if (this.posicion == j.posicion)
            res = this.nombre.compareTo(j.nombre);
        else
            res = this.posicion - j.posicion;
        return res;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPosicion() {
        return posicion;
    }

    
}
