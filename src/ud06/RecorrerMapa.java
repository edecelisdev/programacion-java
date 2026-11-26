package ud06;

import java.util.HashMap;
import java.util.Map;

public class RecorrerMapa {
    public static void main(String[] args) {
        Map<String, Integer> mapa = new HashMap<>();

        mapa.put("Manzanas", 5);
        mapa.put("Naranjas", 10);
        mapa.put("Plátanos", 3);

        // Recorrer el mapa por claves
        for (String clave : mapa.keySet()) {
            int valor = mapa.get(clave);
            System.out.println("Clave: " + clave + ", valor: " + valor);
        }
    }
}
