package ud08.dao.ejemplos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAOFileImpl implements AlumnoDAO {
    private static String FICHERO = "alumnos.csv";

    private Alumno parsear(String linea) {
        String[] partes = linea.split(",");
        return new Alumno(Integer.parseInt(partes[0]), partes[1], partes[2]);
    }

    @Override
    public List<Alumno> listarTodos() throws IOException {
        List<Alumno> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FICHERO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lista.add(parsear(linea));
            }
        }
        return lista;
    }

}
