package ud04.arrays;

public class Alumno {
    private String nombre;
    private double nota;
    private int edad;

    public Alumno(String nombre, double nota, int edad) {
        this.nombre = nombre;
        this.nota = nota;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return nombre + " - Nota: " + nota + ", Edad: " + edad;
    }
}
