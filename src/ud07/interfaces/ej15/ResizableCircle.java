package ud07.interfaces.ej15;

public class ResizableCircle extends Circle implements Resizable {

    public ResizableCircle(double radius) {
        super(radius);
    }
    
    public void resize(int percent) {
        super.setRadius(super.getRadius() * (percent * 1.0) / 100);
    }

    
}
