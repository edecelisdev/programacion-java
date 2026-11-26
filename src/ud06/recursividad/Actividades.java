package ud06.recursividad;

public class Actividades {

    public static int suma(int n) {
        if (n <= 1)
            return 1;

        return n + suma(n - 1);
    }

    public static int potencia(int a, int b) {
        if (b == 0)
            return 1;

        return a * potencia(a, b - 1);
    }

    public static int sumaDigitos(int n) {
        if (n == 0)
            return 0;

        return n % 10 + sumaDigitos(n / 10);
    }

    public static String invertirCadena(String cadena) {
        if (cadena.length() == 1)
            return cadena;
        return cadena.charAt(cadena.length() - 1) 
        + invertirCadena(cadena.substring(0, cadena.length() - 1));
    }

    public static boolean esPalindromo(String cadena) {
        if (cadena.length() <= 1)
            return true;

        return cadena.charAt(0) == cadena.charAt(cadena.length() - 1) 
        && esPalindromo(cadena.substring(1, cadena.length() - 1));
    }

    public static int contarElementos(int[] array, int indice) {
        if (indice == array.length - 1)
            return 1;

        return 1 + contarElementos(array, indice + 1);
    }

    public static boolean buscarNumero(int[] array, int numero, int indice) {
        if (array.length == indice)
            return false;
        if (array[indice] == numero)
            return true;

        return buscarNumero(array, numero, indice + 1);
    }

    public static int contarCaracter(String texto, char caracter, int indice) {

        if (indice == texto.length())
            return 0;
        int respuesta = texto.charAt(indice) == caracter ? 1 : 0;
        
        return respuesta + contarCaracter(texto, caracter, indice + 1);
    }

    public static String aBinario(int numero) {
        if (numero / 2 == 0)
            return numero % 2 + "";

        return aBinario(numero / 2) + numero % 2;
    }

    public static int maximo(int[] array, int indice) {
        if (indice == array.length)
            return array[indice];

        return Math.max(maximo(array, indice), maximo(array, indice + 1));
    }

    public static void mostrarTablaMultiplicar(int numero, int multiplicador) {
        
    }

    public static int mcd(int a, int b) {
        if (a % b == 0)
            return b;

        return mcd(b, a % b);
    }

    public static void main(String[] args) {

        System.out.println("Suma de 6 primeros números: " + suma(6));
        System.out.println("Potencia (2 elevado a 3): " + potencia(2, 3));
        System.out.println("Suma de los dígitos de 236: " + sumaDigitos(236));
        System.out.println("Cadena 'maleta' invertida: " + invertirCadena("maleta"));
        System.out.println("¿123321 es palíndromo?: " + esPalindromo("123321"));
        System.out.println("¿123311 es palíndromo?: " + esPalindromo("123311"));

        int[] array = new int[4];
        System.out.println("Elementos del array desde pos 1: " + contarElementos(array, 1));
        System.out.println("Elementos del array desde pos 3: " + contarElementos(array, 3));

        int[] numeros = {1, 4, 2, 7, 90, 5, 3};

        System.out.println("¿Está el número 5 desde el índice 2?: " + buscarNumero(numeros, 5, 2));
        System.out.println("¿Está el número 1 desde el índice 2?: " + buscarNumero(numeros, 1, 2));

        System.out.println("El carácter 'a' de la palabra 'manzana' aparece " + contarCaracter("manzana", 'a', 0) + " veces desde el índice 0");
        System.out.println("El carácter 'a' de la palabra 'manzana' aparece " + contarCaracter("manzana", 'a', 3) + " veces desde el índice 3");

        System.out.println("El número 12 a binario es igual a: " + aBinario(12));

        System.out.println("Máximo común divisor entre 12 y 8: " + mcd(12, 8));
        System.out.println("Máximo común divisor entre 57 y 12: " + mcd(57, 12));
    }
}
