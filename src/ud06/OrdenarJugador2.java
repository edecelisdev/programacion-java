package ud06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdenarJugador2 {
    public static void main(String[] args) {
        List<Jugador2> lista = new ArrayList<>();

        lista.add(new Jugador2("Iker Casillas", Jugador2.PORTERO, 3));
        lista.add(new Jugador2("Jesús Navas", Jugador2.DELANTERO, 10));
        lista.add(new Jugador2("Xabi Alonso", Jugador2.CENTROCAMPISTA, 4));
        lista.add(new Jugador2("Sergio Ramos", Jugador2.DEFENSA, 2));
        lista.add(new Jugador2("Álvaro Arbeloa", Jugador2.DEFENSA, 1));
        lista.add(new Jugador2("Andrés Iniesta", Jugador2.CENTROCAMPISTA, 12));
        lista.add(new Jugador2("David Villa", Jugador2.DELANTERO, 15));
        lista.add(new Jugador2("Fernando Torres", Jugador2.DELANTERO, 20));
        lista.add(new Jugador2("José Manuel Reina", Jugador2.PORTERO, 1));
        lista.add(new Jugador2("Roberto Soldado", Jugador2.DELANTERO, 12));
        lista.add(new Jugador2("Santiago Cazorla", Jugador2.CENTROCAMPISTA, 5));
        lista.add(new Jugador2("Jordi Alba", Jugador2.DEFENSA, 2));
        lista.add(new Jugador2("Cesc Fábregas", Jugador2.CENTROCAMPISTA, 4));

        Collections.sort(lista, new CompararJugadores());
        lista.forEach(n -> System.out.println(n.getNombre()));
    }
}
