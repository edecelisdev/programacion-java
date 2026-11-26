package ud08.dao.ejercicios1.ejercicio10;

import java.time.LocalDate;

public class Tarea {
    Estado estado;
    String descripcion;
    LocalDate fecha;
    int prioridad;

    public Tarea(Estado estado, String descripcion, LocalDate fecha, int prioridad) {
        this.estado = estado;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        return estado + "|" + descripcion + "|" + fecha + "|"
                + prioridad;
    }
    
    
}
