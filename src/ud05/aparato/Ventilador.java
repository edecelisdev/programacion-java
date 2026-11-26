package ud05.aparato;

public class Ventilador {
    private int velocidad;
    private boolean encendido;
    private double radio;
    private String color;
    public static final int LENTO = 1;
    public static final int MEDIO = 2;
    public static final int RAPIDO = 3;

    public Ventilador() {
        velocidad = LENTO;
        encendido = false;
        radio = 5;
        color = "azul";
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        String respuesta = "Color: " + color + ", Radio: " + radio;
        if (encendido)
            respuesta += ", Velocidad: " + velocidad + ". El ventilador está encendido.";
        else
            respuesta = "El ventilador está apagado.";
        return respuesta;
    }
    
}
