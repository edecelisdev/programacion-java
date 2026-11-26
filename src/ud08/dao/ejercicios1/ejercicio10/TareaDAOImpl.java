package ud08.dao.ejercicios1.ejercicio10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TareaDAOImpl implements TareaDAO {

    private static String FICHERO = "tareas.txt";

    private static Tarea transformarATarea(String linea) {
        Estado estado = Estado.PENDIENTE;
        String descripcion = "";
        int dia = 0;
        int mes = 0;
        int anyo = 0;
        int prioridad = -1;
        LocalDate fecha = null;

        try {
            String[] tarea = linea.split("\\|");
            estado = Estado.valueOf(tarea[0]);
            descripcion = tarea[1];
            dia = Integer.parseInt(tarea[2]);
            mes = Integer.parseInt(tarea[3]);
            anyo = Integer.parseInt(tarea[4]);
            fecha = LocalDate.of(anyo, mes, dia);
            prioridad = Integer.parseInt(tarea[5]);

        } catch (DateTimeException e) {
            fecha = LocalDate.now();
        } catch (NumberFormatException e) {
            prioridad = 0;
        }

        return new Tarea(estado, descripcion, fecha, prioridad);
    }

    private static String transformarAString(Tarea tarea) {
        String estado = tarea.getEstado().name();
        String descripcion = tarea.getDescripcion();
        int dia = tarea.getFecha().getDayOfMonth();
        int mes = tarea.getFecha().getMonthValue();
        int anyo = tarea.getFecha().getYear();
        int prioridad = tarea.getPrioridad();

        return estado + "|" + descripcion
        + "|" + dia + "|" + mes + "|" + anyo
        + "|" + prioridad;
    }

    @Override
    public void escribirTareas(List<Tarea> tareas) throws DAOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO))) {
            for (Tarea tarea : tareas) {
                String res = transformarAString(tarea);
                bw.write(res);
                bw.newLine();
            }
        } catch (FileNotFoundException e) {
            throw new DAOException("Archivo no encontrado");
        } catch (IOException e) {
            throw new DAOException("Error E/S");
        }
    }

    @Override
    public List<Tarea> leerTareas() throws DAOException {
        List<Tarea> listaTareas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FICHERO))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                Tarea res = transformarATarea(linea);
                listaTareas.add(res);
            }
            
        } catch (FileNotFoundException e) {
            throw new DAOException("Archivo no encontrado");
        } catch (IOException e) {
            throw new DAOException("Error E/S");
        }

        return listaTareas;
    }
    
}
