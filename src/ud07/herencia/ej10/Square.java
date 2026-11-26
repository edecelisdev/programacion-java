package ud07.herencia.ej10;

public class Square extends Rectangle {

    public Square(String color, boolean filled, double side) {
        super(color, filled, side, side);
    }

    public Square(double side) {
        super(side, side);
    }

    public Square() {
        super();
    }

    public double getSide() {
        return super.getLenght();
    }

    public void setSide(double side) {
        super.setLenght(side);
        super.setWidth(side);
    }

    public void setWidth(double side) {
        if (side == super.getLenght())
            super.setWidth(side);
    }


    public void setLenght(double side) {
        if (side == super.getWidth())
            super.setLenght(side);
    }

    @Override
    public String toString() {
        return "Square [ " + super.toString() + "]";
    }

    
}
