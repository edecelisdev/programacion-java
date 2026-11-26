package ud07.radiostation;

import java.util.Random;

public class AudioTools {

    private AudioTools() {}

    public static int getDuration(String nombre) {
        Random rd = new Random();
        return rd.nextInt(500);
    }

    public static void play(String nombre) {
        System.out.println("Reproduciendo: " + nombre);
    }
}
