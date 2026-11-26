package ud07.herencia.ej1;

import java.time.LocalDate;

public class GeometricObject {
    private String color;
    private boolean filled;
    private LocalDate dateCreated;
    
    public GeometricObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public GeometricObject() {
        this("white", false);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    @Override
    public String toString() {
        return "Created on " + dateCreated + "\ncolor: " + color +
        " and filled: " + filled;
    }

    

    
}
