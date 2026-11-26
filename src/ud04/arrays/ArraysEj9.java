package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysEj9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] palabras = {"casa", "perro", "gato", "casa", "hijo", "hija"};
        String[] copiaPalabras;
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("Escriba el número de la operación:");
            System.out.println("1. Contar");
            System.out.println("2. Modificar");
            System.out.println("3. Eliminar");
            System.out.println("4. Insertar");
            System.out.println("5. Mostrar");
            System.out.println("6. Terminar");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1: {
                    System.out.println("Dime una palabra y te diré cuántas veces aparece: ");
                    String pCuantas = sc.nextLine();
                    int cont = 0;

                    for (String p : palabras) {
                        if (p != null && p.equals(pCuantas))
                            cont++;
                    }

                    System.out.println("La palabra '" + pCuantas + "' aparece " + cont + " veces.");
                    break;
                }

                case 2: {
                    System.out.println("Dime la palabra a reemplazar:");
                    String reemplazar = sc.nextLine();
                    System.out.println("Dime la palabra nueva:");
                    String pNueva = sc.nextLine();

                    for (int i = 0; i < palabras.length; i++) {
                        if (palabras[i] != null && palabras[i].equals(reemplazar))
                            palabras[i] = pNueva;
                    }
                    break;
                }

                case 3: {
                    System.out.println("Dime una palabra y la eliminaré del array:");
                    String eliminar = sc.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < palabras.length; i++) {
                        if (palabras[i] != null && palabras[i].equals(eliminar)) {
                            for (int j = i; j < palabras.length - 1; j++)
                                palabras[j] = palabras[j + 1];
                            encontrado = true;
                        }
                    }
                    copiaPalabras = Arrays.copyOf(palabras, palabras.length - 1);
                    palabras = copiaPalabras;

                    if (!encontrado)
                        System.out.println("La palabra no está en el array.");
                    break;
                }

                case 4: {
                    System.out.println("Dime una palabra para insertar:");
                    String insertar = sc.nextLine();
                    System.out.println("Dime el índice:");
                    int indice = sc.nextInt();
                    sc.nextLine();

                    if (indice < 0 || indice > palabras.length) {
                        System.out.println("Índice inválido.");
                        break;
                    }

                    copiaPalabras = Arrays.copyOf(palabras, palabras.length + 1);

                    for (int i = palabras.length - 1; i >= indice; i--)
                        copiaPalabras[i + 1] = copiaPalabras[i];

                    copiaPalabras[indice] = insertar;

                    palabras = copiaPalabras; // ACTUALIZAR EL ARRAY ORIGINAL
                    break;
                }

                case 5: {
                    System.out.println("Array: " + Arrays.toString(palabras));
                    System.out.println("Longitud: " + palabras.length);
                    break;
                }

                case 6: {
                    System.out.println("Programa terminado.");
                    break;
                }

                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}