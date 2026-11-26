package ud07.electricadecadiz;

public class Cliente {
    private String dni;
    private double contadorEnergiaConsumida;
    private double energiaConsumida;
    private double potenciaContratada;

    public Cliente(String dni, double potenciaContratada) {
        this.dni = dni;
        this.potenciaContratada = potenciaContratada;
        energiaConsumida = 0;
        potenciaContratada = 0;
    }

    public void actualizarEnergiaConsumida(double nuevaLecturaContador) {
        energiaConsumida = nuevaLecturaContador - contadorEnergiaConsumida;
        contadorEnergiaConsumida = nuevaLecturaContador;
    }

    public double importeFactura() {
        double res = 0;
        for (Tramo t : Tramo.values()) {
            if (t.esValido(potenciaContratada)) {
                res = t.getTerminoFijo() + energiaConsumida * t.getCosteKwh();
                break;
            }        
        }
        return res;
    }

    public String getDni() {
        return dni;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((dni == null) ? 0 : dni.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
        if (dni == null) {
            if (other.dni != null)
                return false;
        } else if (!dni.equals(other.dni))
            return false;
        return true;
    }

    
}
