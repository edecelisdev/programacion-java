package ud08.dao.ejercicios1.ejercicio10;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class GestorTareas {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 0;
        TareaDAO dao = new TareaDAOImpl();
        try {
            List<Tarea> tareas = dao.leerTareas();
            while (n != 3) {
                System.out.println("Seleccione una de las opciones: \n" +
                    "1. Añadir tarea nueva.\n" +
                    "2. Mostrar todas las tareas.\n" +
                    "3. Salir."
                );
                n = sc.nextInt();
                sc.nextLine();

                switch (n) {
                    case 1:
                        System.out.println("Introduce la tarea con el formato: DESC|DIA|MES|AÑO|PRIORIDAD");
                        String linea = sc.nextLine();
                        Tarea t = solicitarDatos(linea);
                        tareas.add(t);
                        dao.escribirTareas(tareas);
                        break;
                    case 2:
                        System.out.println("Lista de tareas:");
                        for (Tarea tar : tareas) {
                            System.out.println(tar);
                        }

                        break;
                    default:
                        break;
                }

                System.out.println();
            }
        } catch (DAOException e) {
            e.getMessage();
        }
        
    }

    private static Tarea solicitarDatos(String linea) {
        Estado estado = Estado.PENDIENTE;
        String descripcion = "";
        int dia = 0;
        int mes = 0;
        int anyo = 0;
        int prioridad = -1;
        LocalDate fecha = null;

        try {
            String[] tarea = linea.split("\\|");
            descripcion = tarea[0];
            dia = Integer.parseInt(tarea[1]);
            mes = Integer.parseInt(tarea[2]);
            anyo = Integer.parseInt(tarea[3]);
            fecha = LocalDate.of(anyo, mes, dia);
            prioridad = Integer.parseInt(tarea[4]);

        } catch (DateTimeException e) {
            fecha = LocalDate.now();
        } catch (NumberFormatException e) {
            prioridad = 0;
        }

        return new Tarea(estado, descripcion, fecha, prioridad);
    }
}
