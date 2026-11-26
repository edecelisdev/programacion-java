package ud01;

public class VariablesTiposPrimitivos {
    public static void main(String[] args) {
        // Constante: el valor que no puede cambiar
        final int VELOCIDAD_LUZ = 299_792_458;

        // Tipos enteros
        byte edad = 30; // 8 bits
        short anio = 2018; // 16 bits
        int id = 1234; // 32 bits
        long horaMilisegundos = 777_224_349; // 64 bits
        
        // Tipos con decimales
        float estatura = 1.80F; // 32 bits, se añade F para que sea float
        double resultado = 962.4569872; // 64 bits, por defecto double

        // Mostrar valores en pantalla
        System.out.println("velocidad de la luz: " + VELOCIDAD_LUZ);
        System.out.println("Edad: " + edad);
        System.out.println("Año: " + anio);
        System.out.println("ID: " + id);
        System.out.println("Hora en milisegundos: " + horaMilisegundos);
        System.out.println("Estatura: " + estatura);
        System.out.println("Resultado: " + resultado);

        // Booleano y carácter
        boolean esCierto = false;
        char letra = 'A';

        System.out.println("Es cierto: " + esCierto); // True o false
        System.out.println("Letra " + letra); // un solo carácter
    }
}
