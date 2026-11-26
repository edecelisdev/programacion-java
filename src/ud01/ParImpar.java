package ud01;

public class ParImpar {
    public static void main(String[] args) {
        
        // Declaramos las variables a utilizar.
        int numero = 33;
        int resto = numero % 2;

        // Utilizamos el operador ternario que nos asignará a la variable resultado si es par o impar.
        String resultado = resto == 0 ? "par." : "impar.";

        // Escribimos la sentencia que muestra el resultado en pantalla.
        System.out.println("El número " + numero + " es " + resultado);
    }
}
