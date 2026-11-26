package ud07.electricadecadiz;

import java.util.HashSet;
import java.util.Set;

public class Electrica {
    private Set<Cliente> clientes;

    public Electrica() {
        clientes = new HashSet<>();
    }

    public void agregaCliente(Cliente nuevoCliente) {
        clientes.add(nuevoCliente);
    }

    public int cantidadClientesPaneles() {
        int res = 0;

        for (Cliente cliente : clientes) {
            if (cliente instanceof ClientePaneles)
                res++;
        }

        return res;
    }

    public double getFacturacionTotal() {
        double total = 0;
        for (Cliente cliente : clientes) {
            total += cliente.importeFactura();
        }
        return total;
    }
}
