package ud05.ciclo;

public class TestAlumno {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("48392039J");
        a1.setEdad(19);

        Alumno a2 = new Alumno("38493892B", 20);
        
        a1.setTrimestreUno(7);
        a1.setTrimestreDos(3);
        a1.setTrimestreTres(4);

        a2.setTrimestreDos(8);
        a2.setTrimestreTres(9);

        a1.informeAlumno();
        a2.informeAlumno();
    }
}
