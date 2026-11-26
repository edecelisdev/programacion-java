package ud07.electricadecadiz;

public class ClienteSmart extends Cliente {
    private double porcentajeDescuento;

    public ClienteSmart(String dni, double potenciaContratada, double porcentajeDescuento) {
        super(dni, potenciaContratada);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double importeFactura() {
        double fact = super.importeFactura();
        return fact - fact * porcentajeDescuento / 100;
    }

    
}
