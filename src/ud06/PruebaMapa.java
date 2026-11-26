package ud06;

import java.util.HashMap;
import java.util.Map;

public class PruebaMapa {
    public static void main(String[] args) {
        Map<String, Punto> mapa = new HashMap<>();

        // Crear objetos Punto
        Punto punto1 = new Punto(3, 4);
        Punto punto2 = new Punto(5, 6);
        Punto punto3 = new Punto(7, 8);

        // Añadir elementos al mapa
        mapa.put("A", punto1);
        mapa.put("B", punto2);
        mapa.put("C", punto3);

        Punto punto = mapa.get("C");
        System.out.println(punto);
    }
}
