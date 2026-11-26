package ud07.electricadecadiz;

public class ClientePaneles extends Cliente {
    private double energiaInyectada;
    private double contadorEnergiaInyectada;
    public ClientePaneles(String dni, double potenciaContratada) {
        super(dni, potenciaContratada);
        energiaInyectada = 0;
        contadorEnergiaInyectada = 0;
    }

    public void actualizarEnergiaInyectada(double nuevaLecturaContador) {
        energiaInyectada = nuevaLecturaContador - contadorEnergiaInyectada;
        contadorEnergiaInyectada = nuevaLecturaContador;
    }

    @Override
    public double importeFactura() {
        return super.importeFactura() - (energiaInyectada * 0.0034);
    }

    
}
