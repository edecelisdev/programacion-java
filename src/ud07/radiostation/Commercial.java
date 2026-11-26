package ud07.radiostation;

public class Commercial extends SingleAudioElement {

    public Commercial(String name, String fileName, int benefit) {
        super(name, fileName, benefit);
    }
    
    public int getBenefit() {
        return super.profit();
    }

}
