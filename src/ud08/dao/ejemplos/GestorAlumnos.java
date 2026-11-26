package ud08.dao.ejemplos;

import java.util.List;

public class GestorAlumnos {
    public static void main(String[] args) throws Exception {
        AlumnoDAO dao = new AlumnoDAOFileImpl();

        List<Alumno> lista = dao.listarTodos();
        for (Alumno alumno : lista) {
            System.out.println(alumno);
        }
    }
}
