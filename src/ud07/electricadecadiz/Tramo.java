package ud07.electricadecadiz;

public enum Tramo {
    BAJO(5, 0.00138) {
        @Override
        public boolean esValido(double potenciaContratada) {
            return potenciaContratada < 3.4;
        }
    },

    MEDIO(7, 0.00276) {
        @Override
        public boolean esValido(double potenciaContratada) {
            return potenciaContratada >= 3.4 && potenciaContratada <= 6.4;
        }
    },

    ALTO(9, 0.01104) {
        @Override
        public boolean esValido(double potenciaContratada) {
            return potenciaContratada > 6.4;
        }        
    };

    private int terminoFijo;
    private double costeKwh;

    private Tramo(int terminoFijo, double costeKwh) {
        this.terminoFijo = terminoFijo;
        this.costeKwh = costeKwh;
    }

    public abstract boolean esValido(double potenciaContratada);

    public int getTerminoFijo() {
        return terminoFijo;
    }

    public double getCosteKwh() {
        return costeKwh;
    }

    
}
