package examenes.aparcabicicletas;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class GestorAparcaBicicletas {
    private Map<String, Barrio> barrios;
    private List<AparcaBicicleta> aparcaBicicletas;

    public GestorAparcaBicicletas() {
        barrios = new TreeMap<>();
        aparcaBicicletas = new ArrayList<>();
        cargarDatos();
    }

    public void cargarDatos() {
        Scanner sc = new Scanner(System.in);
        String[] cadena;
        do {
            cadena = sc.nextLine().split(",");
            if (cadena.length == 6) {
                if (!barrios.containsKey(cadena[3]))
                    barrios.put(cadena[3], new Barrio(cadena[3]));

                AparcaBicicleta a = new AparcaBicicleta(Integer.parseInt(cadena[2]), Double.parseDouble(cadena[0]),
                        Double.parseDouble(cadena[1]), cadena[3], Integer.parseInt(cadena[4]), cadena[5].equals("SI"));
                aparcaBicicletas.add(a);

                Barrio b = barrios.get(cadena[3]);
                b.agregarAparcabicicleta(a);
            }
        } while (!"FIN".equals(cadena[0]));
        sc.close();
    }

    public void informePorBarrio() {
        System.out.println("======================================");
        System.out.println("INFORME 1: APARCABICICLETAS POR BARRIO");
        System.out.println("======================================\n");

        for (String nombre : barrios.keySet()) {
            barrios.get(nombre).imprimirInforme();
            System.out.println();
        }
    }

    public void informePorId() {
        System.out.println("=====================================");
        System.out.println("INFORME 2: TODOS LOS APARCABICICLETAS");
        System.out.println("=====================================\n");

        System.out.printf("%-6s%-32s%-6s%-12s%-30s%-30s\n", "ID", "BARRIO", "AROS", "INSTALADO", "COORDENADAX",
                "COORDENADAY");
        System.out.println("-".repeat(6 + 32 + 6 + 12 + 30 + 30));

        aparcaBicicletas.sort(new CompararAparcaBicicletas());
        for (AparcaBicicleta a : aparcaBicicletas) {
            System.out.printf("%-6d%-32s%-6d%-12s%-30.15f%-30.15f\n", a.getId(), a.getBarrio(), a.getAros(),
                    a.isInstalado() ? "SI" : "NO", a.getX(), a.getY());
        }

    }

    public static void main(String[] args) {
        GestorAparcaBicicletas gestor = new GestorAparcaBicicletas();
        System.out.println();
        gestor.informePorBarrio();
        gestor.informePorId();
    }
}
