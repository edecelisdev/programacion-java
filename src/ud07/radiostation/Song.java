package ud07.radiostation;

public class Song extends SingleAudioElement {

    public Song(String name, String fileName, int cost) {
        super(name, fileName, -cost);
    }
    
    public int getCost() {
        return super.profit();
    }
    
}
