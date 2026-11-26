package ud07.radiostation;

public class SingleAudioElement extends AudioElement {
    private String fileName;
    private int duration;
    private int profit;

    public SingleAudioElement(String name, String fileName, int profit) {
        super(name);
        this.fileName = fileName;
        this.profit = profit;
        this.duration = AudioTools.getDuration(this.fileName);
    }

    @Override
    public int duration() {
        return duration;
    }

    @Override
    public void play() {
        AudioTools.play(fileName);
    }

    @Override
    public int profit() {
        return profit;
    }

    @Override
    public String toString() {
        return super.toString();
    }
    
    
}
