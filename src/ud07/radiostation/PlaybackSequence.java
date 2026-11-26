package ud07.radiostation;

import java.util.ArrayList;
import java.util.List;

public class PlaybackSequence extends AudioElement{
    private List<AudioElement> elementos;

    public PlaybackSequence(String name) {
        super(name);
        elementos = new ArrayList<>();
    }

    public void add(AudioElement a) {
        elementos.add(a);
    }

    private boolean valido(int n) {
        boolean pos = false;
        if (n < elementos.size() && n >= 0)
            pos = true;

        return pos;
    }

    public void set(int pos, AudioElement a) {
        if (valido(pos))
            elementos.set(pos, a);
    }

    public void remove(int pos) {
        if (valido(pos))
            elementos.remove(pos);
    }

    public void insert(int pos, AudioElement a) {
        if (valido(pos))
            elementos.add(pos, a);
    }

    @Override
    public int duration() {
        int total = 0;
        for (AudioElement a : elementos) {
            total += a.duration();
        }
        return total;
    }

    @Override
    public void play() {
        for (AudioElement a : elementos) {
            a.play();
        }
    }

    @Override
    public int profit() {
        int total = 0;
        for (AudioElement a : elementos) {
            total += a.profit();
        }
        return total;
    }

    @Override
    public String toString() {
        String info = super.toString() + " {";
        for (AudioElement a : elementos)
            info += a + ", ";
        
        if (elementos.size() > 0)
            info = info.substring(0, info.length() - 2);

        info += "}";

        return info;
    }
    
    
}
