package ud07.radiostation;

public abstract class AudioElement {
    private String name;

    public AudioElement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract public void play();
    abstract public int duration();
    abstract public int profit();
    
    public String toString() {
        return name + " (" + duration() + ")";
    }


}
