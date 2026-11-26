package ud08.dao;

import java.io.IOException;
import java.util.List;

public interface AlumnoDAO {
    List<Alumno> listarTodos() throws IOException;
}
