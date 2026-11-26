package examenes.aparcabicicletas;

import java.util.ArrayList;
import java.util.List;

public class Barrio {
    private String nombre;
    private List<AparcaBicicleta> aparcaBicicletas;

    public Barrio(String nombre) {
        this.nombre = nombre;
        aparcaBicicletas = new ArrayList<>();
    }

    public void agregarAparcabicicleta(AparcaBicicleta a) {
        aparcaBicicletas.add(a);
    }

    public int getCantidad() {
        return aparcaBicicletas.size();
    }

    public int getCantidadInstalados() {
        int res = 0;
        for (AparcaBicicleta a : aparcaBicicletas) {
            res += a.isInstalado() ? 1 : 0;
        }
        return res;
    }

    public List<AparcaBicicleta> getAparcaBicicletasOrdenados() {
        List<AparcaBicicleta> copia = new ArrayList<>(List.copyOf(aparcaBicicletas));
        copia.sort(new CompararAparcaBicicletas());
        return copia;
    }

    public void imprimirInforme() {
        System.out.printf("Barrio: %s\nCantidad de aparcabicicletas: %d\nAparcabicicletas instalados: %d%n",
        nombre, getCantidad(), getCantidadInstalados());
        
        for (AparcaBicicleta a : getAparcaBicicletasOrdenados()) {
            System.out.println("  " + a);
        }
    }

    @Override
    public String toString() {
        return nombre;
    }
    
}
