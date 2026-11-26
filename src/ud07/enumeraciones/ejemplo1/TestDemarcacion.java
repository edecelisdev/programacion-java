package ud07.enumeraciones.ejemplo1;

public class TestDemarcacion {
    public static void main(String[] args) {
        Demarcacion delantero = Demarcacion.DELANTERO;
        Demarcacion defensa = Demarcacion.DEFENSA;

        // Devuelve un String con el nombre de la constante
        System.out.println("delantero.name() = " + delantero.name());
        System.out.println("defensa.name() = " + defensa.name());

        // Devuelve un entero con la posición de la constante según esté declarada
        System.out.println("delantero.ordinal() = " + delantero.ordinal());

        // Compara el enum con el parámetro según el orden en el que están declaradas las constantes
        System.out.println("delantero.compareTo(defensa) = " + delantero.compareTo(defensa));
        System.out.println("delantero.compareTo(delantero) = " + delantero.compareTo(delantero));

        // Recorre todas las constantes de enumeración
        for (Demarcacion d : Demarcacion.values()) {
            System.out.println(d.toString() + " - ");
        }
    }
}
