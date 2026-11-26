package ud07.interfaces.ejemplo;

public class Rectangle implements Shape {
    private int lenght, width;
    
    public Rectangle(int width, int lenght) {
        this.width = width;
        this.lenght = lenght;
    }

    @Override
    public double getArea() {
        return width * lenght;
    }

    @Override
    public String toString() {
        return "Rectangle [width=" + width + ", lenght=" + lenght + "]";
    }

    
}
