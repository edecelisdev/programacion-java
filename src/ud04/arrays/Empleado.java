package ud04.arrays;

public class Empleado {
    private String nombre;
    private double salario;
    private int edad;
    
    public Empleado(String nombre, double salario, int edad) {
        this.nombre = nombre;
        this.salario = salario;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return nombre + " - Salario: " + salario + ", Edad: " + edad;
    }
}
