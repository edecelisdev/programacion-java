package ud04.arrays;

import java.util.Arrays;
import java.util.Random;

public class VectorPuntos {
    public static void main(String[] args) {
        Random rd = new Random();

        Punto[] vectorPuntos = new Punto[5];

        for (int i = 0; i < vectorPuntos.length; i++) {
            int x = rd.nextInt(10);
            int y = rd.nextInt(10);
            Punto coordenadas = new Punto(x, y);
            vectorPuntos[i] = coordenadas;
        }

        System.out.println("Array de puntos: " + Arrays.toString(vectorPuntos));

        double maxDistancia = vectorPuntos[0].distanciaOrigen();
        Punto masAlejado = vectorPuntos[0];

        for (int i = 1; i < vectorPuntos.length; i++) {
            double actual = vectorPuntos[i].distanciaOrigen();

            if (actual > maxDistancia) {
                masAlejado = vectorPuntos[i];
                maxDistancia = actual;
            }
                
        }

        System.out.println("Punto más alejado del origen: " + masAlejado.toString());
    }
}
