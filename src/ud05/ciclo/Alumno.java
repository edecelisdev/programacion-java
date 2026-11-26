package ud05.ciclo;

public class Alumno {
    private String dni;
    private int edad;
    private int trimestreUno;
    private int trimestreDos;
    private int trimestreTres;
    
    public Alumno(String dni) {
        this(dni, 18);
    }

    public Alumno(String dni, int edad) {
        this.dni = dni;
        this.edad = edad;
        trimestreUno = -1;
        trimestreDos = -1;
        trimestreTres = -1;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    public int getTrimestreUno() {
        return trimestreUno;
    }

    public int getTrimestreDos() {
        return trimestreDos;
    }

    public int gettrimestreTres() {
        return trimestreTres;
    }

    

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setTrimestreUno(int trimestreUno) {
        this.trimestreUno = trimestreUno;
    }

    public void setTrimestreDos(int trimestreDos) {
        this.trimestreDos = trimestreDos;
    }

    public void setTrimestreTres(int trimestreTres) {
        this.trimestreTres = trimestreTres;
    }

    

    @Override
    public String toString() {
        return "Alumno [DNI = " + dni + ", edad = " + edad + ", nota T1 = " + trimestreUno + ", nota T2 = "
                + trimestreDos + ", nota T3 = " + trimestreTres + "]";
    }

    public double notaFinal() {
        double resultado = -1;

        if (trimestreUno != -1 && trimestreDos != -1 && trimestreTres != -1)
            resultado = (trimestreUno + trimestreDos + trimestreTres) / 3.0;

        return resultado;
    }

    public void informeAlumno() {
        System.out.println(toString() + " Nota final: " + notaFinal());
    }
}
