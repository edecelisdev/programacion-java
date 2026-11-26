package ud08.dao.ejemplos;

public class Alumno {
    private int id;
    private String nombre;
    private String ciclo;

    // Constructor completo
    public Alumno(int id, String nombre, String ciclo) {
        this.id = id;
        this.nombre = nombre;
        this.ciclo = ciclo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    @Override
    public String toString() {
        return "Alumno [id=" + id + ", nombre=" + nombre + ", ciclo=" + ciclo + "]";
    }
    
    
}
