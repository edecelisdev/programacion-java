package ud05.ejercicios_iniciales;

public class Circulo {
    private double radio;
    private String color;

    // Constructor por defecto / constructor vacío
    public Circulo() {
        this(1.0, "rojo");
    }

    // COnstructores con parámetros
    public Circulo(double radio) {
        this(radio,"rojo");
    }

    public Circulo(double radio, String color) {
        this.radio = radio;
        this.color = color;
    }

    // Constructor de copias
    public Circulo(Circulo circulo) {
        this.radio = circulo.radio;
        this.color = circulo.color;
    }

    // Métodos getter
    public double getRadio() {
        return radio;
    }

    public String getColor() {
        return color;
    }

    public double getArea() {
        return radio * radio * Math.PI;
    }

    // Método toString() sobreescrito
    @Override
    public String toString() {
        return String.format("Círculo [Radio: %.2f, Color: %s]", radio, color);
    }
    
}
