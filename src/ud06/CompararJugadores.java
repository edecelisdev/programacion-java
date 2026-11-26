package ud06;

import java.util.Comparator;

public class CompararJugadores implements Comparator<Jugador2>  {
    
    @Override
    public int compare(Jugador2 j1, Jugador2 j2) {
        return j1.getNombre().compareToIgnoreCase(j2.getNombre());
    }
}
