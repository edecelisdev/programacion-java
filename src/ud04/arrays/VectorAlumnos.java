package ud04.arrays;

import java.util.Arrays;

public class VectorAlumnos {
    public static void main(String[] args) {

        Alumno uno = new Alumno("Manuel", 8.5, 18);
        Alumno dos = new Alumno("Fernando", 2.6, 20);
        Alumno tres = new Alumno("Diego", 3.2, 19);
        Alumno cuatro = new Alumno("Hugo", 5.1, 21);
        Alumno cinco = new Alumno("Pepe", 10, 20);
        Alumno[] alumnos = {uno, dos, tres, cuatro, cinco};
        Alumno[] aprobados = new Alumno[5];

        int k = 0;
        for (int i = 0; i < alumnos.length; i++) {
            if (alumnos[i].getNota() >= 5)
                aprobados[k++] = alumnos[i];
        }

        double suma = 0;
        for (int i = 0; i < alumnos.length; i++) {
            suma += alumnos[i].getNota();
        }
        double media = suma / alumnos.length;

        Alumno masJoven = alumnos[0];
        for (int i = 1; i < alumnos.length; i++) {
            if (alumnos[i].getEdad() < masJoven.getEdad())
                masJoven = alumnos[i];
        }

        System.out.println("Todos los alumnos: " + Arrays.toString(alumnos));
        System.out.println("Alumnos aprobados: ");
        System.out.println(Arrays.toString(aprobados));
        System.out.println("Nota media: ");
        System.out.println(media);
        System.out.println("Alumno más joven: ");
        System.out.println(masJoven.getNombre());

    }
}
