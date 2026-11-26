package ud05.hospital;

import java.util.Random;

public class Paciente {
    private String nombre;
    private int edad;
    private int estado;


    public Paciente(String nombre, int edad) {
        Random rd = new Random();
        this.nombre = nombre;
        this.edad = edad;
        estado = rd.nextInt(5) + 1;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getEstado() {
        return estado;
    }

    public void mejorar() {
        estado += 1;
    }

    public void empeorar() {
        estado -= 1;
    }

    @Override
    public String toString() {
        return nombre + " " + edad + " " + estado;
    }

    public int compararCon(Paciente o) {
        int resultado;
        if (estado != o.estado) {
            resultado = o.estado - estado;
        } else {
            if (edad > o.edad)
                resultado = edad - o.edad;
            else
                resultado = o.edad - edad;
        }
        return resultado;
    }


}
