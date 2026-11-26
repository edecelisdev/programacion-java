package ud05.empresa;

import java.time.LocalDate;

public class Empleado {
    private String nombre;
    private String dni;
    private int anioIngreso;
    private double sueldoBrutoAnual;

    public Empleado(String nombre, String dni, int anioIngreso, double sueldoBrutoAnual) {
        this.nombre = nombre;
        this.dni = dni;
        this.anioIngreso = anioIngreso;
        this.sueldoBrutoAnual = sueldoBrutoAnual;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getAnioIngreso() {
        return anioIngreso;
    }

    public double getSueldoBrutoAnual() {
        return sueldoBrutoAnual;
    }

    public int antiguedad() {
        int anioActual = LocalDate.now().getYear();
        return (anioIngreso <= anioActual) ? anioActual - anioIngreso : -1;
    }

    public void incrementarSueldo(double porcentaje) {
        sueldoBrutoAnual += sueldoBrutoAnual * porcentaje / 100;
    }

    @Override
    public String toString() {
        return String.format("\nNombre: %s\nDNI: %s\nAño de ingreso: %d\nSueldo bruto anual: %.2f euros", nombre, dni, anioIngreso, sueldoBrutoAnual);
    }

    public boolean equals(Empleado e) {
        return dni == e.dni;
    }

    public int compararCon(Empleado e) {
        return dni.compareTo(e.dni);
    }

    public static double calcularIRPF(double salario) {
        double irpf = 0;
        if (salario >= 0 && salario < 800)
            irpf = 3;
        else if (salario < 1000)
            irpf = 10;
        else if (salario < 1500)
            irpf = 15;
        else if (salario < 2100)
            irpf = 20;
        else
            irpf = 30;
        return irpf;
    }
}
