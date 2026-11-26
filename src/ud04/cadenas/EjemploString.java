package ud04.cadenas;

public class EjemploString {
    public static void main(String[] args) {
        
        // 1. Concatenación
        String cad1 = "Hola";
        cad1 = cad1 + " mundo";
        System.out.println("Concatenación: " + cad1);

        // 2. Comparación
        String cad2 = "Hola";
        String cad3 = "hola";
        System.out.println("Comparación con equals: " + cad2.equals(cad3));
        System.out.println("Comparación ignorando mayúsculas: " + cad2.equalsIgnoreCase(cad3));

        // 3. Carácter en un índice
        String cad4 = "Programación";
        System.out.println("Carácter en índice 3: " + cad4.charAt(3));

        // 4. Longitud
        String cad5 = "Hola ";
        System.out.println("Longitud de Hola : " + cad5.length());

        // 5. Trim
        String cad6 = "  espacios  ";
        System.out.println("Antes del trim: '" + cad6 + "' longitud: " + cad6.length());
        cad6 = cad6.trim();
        System.out.println("Después del trim: '" + cad6 + "' longitud: " + cad6.length());

        // 6. Comparación alfabética
        String cad7 = "hola";
        String cad8 = "HOLA";
        System.out.println("Comparación alfabética: " + cad7.compareTo(cad8));

        // Comparación alfabética ignorando mayúsculas (Línea dividida)
        int cmp = cad7.compareToIgnoreCase(cad8);
        System.out.println("Comparación alfabética ignorando mayúsculas: " + cmp);
    }
}
