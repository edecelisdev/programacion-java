package ud08.dao.ejemplos;

import java.io.IOException;
import java.util.List;

public interface AlumnoDAO {
    List<Alumno> listarTodos() throws IOException;
}
