package ud08.dao.ejercicios1.ejercicio10;

import java.util.List;

public interface TareaDAO {
    List<Tarea> leerTareas() throws DAOException;
    void escribirTareas(List<Tarea> tareas) throws DAOException;
}
