package ud08.ej_excepciones_3;

public class CuantaBancaria {
    private String titular;
    private double saldo;

    public CuantaBancaria(String titular, double saldo) throws IllegalArgumentException {
        if (titular.isEmpty())
            throw new IllegalArgumentException("El titular no puede estar vacío");
        if (saldo < 0)
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    
}
